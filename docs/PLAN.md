# Átnézés és terv

Dátum: 2026-12-22 · Alap: `docs/SPEC.md` 1.1, `route.json`, a `c27434d` commit · Alkalmazáskód nem készült.

## Összefoglaló

- A mostani projekt lefordul, a sablon egyetlen unit tesztje sikeres, a lint 0 hibát és 19 figyelmeztetést ad.
- A `route.json` az átnézéskor nem került be az APK-ba, mert a mappa neve `assests` volt. **Azóta javítva.**
- A SPEC 1.1 verziói együtt nem fordultak le: a Compose BOM 2026.11.01 `compileSdk 37.1`-et kér, nem 37-et. **A SPEC 1.2-ben javítva.**
- A targetSdk 37 ellen nem találtam akadályt. A lépésolvasást telefonon kell igazolni.
- A kérdéseket 2026-12-22-én mind a javaslat szerint döntöttük el (5. pont), a SPEC 1.2 már ezeket tartalmazza.

## 1. Ellentmondások, hiányok, kockázatok

### 1.1 A projektben javítandó

| # | Találat | Javaslat |
|---|---|---|
| P1 | `app/src/main/assests/route.json`: elgépelt mappa. Az elkészült APK-ban ellenőriztem, a fájl nincs benne. | **Kész:** átnevezve `assets`-re |
| P2 | A `terkep_elonezet.png` (997 KB) előnézeti kép, de bekerül az APK-ba. | Áthelyezés a `res` mappán kívülre, a `.gitignore` igazításával |
| P3 | Az `allowBackup="true"` és az üres mentési szabályok miatt az adatbázis a Google Drive-ra kerülhet. Ez ellentmond a „minden adat a telefonon marad" elvnek. | `allowBackup="false"`, és a `data_extraction_rules.xml`-ben a felhőmentés és az eszközök közti átvitel kizárása. Az `allowBackup="false"` önmagában az átvitelt nem tiltja. |
| P4 | A sablon dinamikus színeket használ, ezek felülírnák a SPEC 10. pont színeit. | Kikapcsolás a téma elkészítésekor |
| P5 | A `map_background.webp` nincs a gitben (szándékosan). Amint a kód hivatkozik rá, friss klónból nem fordul le a projekt. | Rövid megjegyzés a README-ben |

A `route.json` tartalma rendben van: 11 állomás, 10 szakasz, a szakaszok összekapcsolódnak, a mérföld–km átváltás és a szakaszhosszak egyeznek, minden koordináta 0 és 1 közötti.

### 1.2 Ellentmondások a SPEC-ben

| # | Találat | Javaslat |
|---|---|---|
| E1 | 9. pont: `compileSdk 37` és BOM 2026.11.01. A BOM a Compose 1.13.0-t hozza, amely 37.1-et kér. A SPEC indoklása még az 1.12-re vonatkozik. | 1. kérdés |
| E2 | 2. pont: „Kezdés: **alapból** most", tehát más is választható. 6.6: az „Indulás" gomb rögzíti az időpontot. | 3. kérdés |
| E3 | 5.2: az olvasás 9 napra megy vissza, a hiányt viszont csak 10 nap után jelezzük. A kettő közti adat csendben elveszhet. | A hiányt a tényleges olvasási ablak kezdetéhez mérjük, tehát 9 naptól jelezzük |
| E4 | 5.3: a jelölő egy megnyitáson belül nem mehet vissza. 4.5: kézi bejegyzés törlése visszazárhat állomást. | A tiltás csak az élő szenzoradatra és a szinkronra vonatkozzon; törlés és szerkesztés után a jelölő visszamehet |
| E5 | 5.5: az engedély visszavonásánál csak sáv jelenik meg. A dokumentáció szerint ilyenkor a **feliratkozás is törlődik**, így a kiesett lépések nem pótolhatók. | Újraengedélyezéskor azonnali feliratkozás, a kiesett időszak jelzése és kézi pótlás felajánlása |
| E6 | 9. pont: két engedély szerepel. A WorkManager további négyet hoz: `WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`. | A `FOREGROUND_SERVICE` eltávolítása a manifestből és ellenőrzés; a többi maradjon. Előtér-szolgáltatást nem használunk. |
| E7 | 9. pont: az `INTERNET` engedélyt el kell távolítani. A javasolt készlet egyesített manifestjében **nincs ilyen**. | A `tools:node="remove"` maradjon védelemnek, mellé automatikus ellenőrzés |

### 1.3 Hiányok az algoritmusban

| # | Hiány | Javaslat |
|---|---|---|
| H1 | **A folyamatban lévő óra vége.** Ha `endAt` az óra vége, az interpolált érkezés a jövőbe eshet. | Folyamatban lévő óránál `endAt` = az olvasás ideje, és minden szinkron frissíti. Az érkezés ezért az óra lezárásáig néhány percet mozoghat; új értesítést ez nem küld. |
| H2 | **Lebegőpontos határ.** A sok `Double` összeg lehet 217 299,9999 m, így az állomás nem nyílna meg pontosan 217,3 km-nél. | Összehasonlítás 1 mm-es tűréssel, külön teszttel |
| H3 | **Órahatár az olvasásnál.** A referencia szerint a `setTimeRange` kezdete és vége is beleértendő. A tört első óra és a következő blokk határán duplázás lehetséges. | Ezredmásodperces, egymást nem fedő tartományok; telefonos ellenőrzés |
| H4 | **Debug lépések.** Ha a `step_bucket` táblába írunk, a `max()` miatt a hamis érték tartósan elfedi a valódit. | Debug lépés csak `FakeStepSource`-ból, külön debug adatbázisba |
| H5 | **Kikapcsolt értesítés.** Ha a `notifiedAt` üres marad, bekapcsoláskor egyszerre jönnének a régi értesítések. | Kikapcsolt típusnál vagy hiányzó engedélynél az esemény kezeltnek számít; pótlás csak csendes óra miatt. „Közeledsz" nem megy ki, ha az állomást már elérted. |
| H6 | **Hiányzó tárolt adatok:** testmagasság, bemutató állapota, heti összegzés és séta-emlékeztető utolsó ideje, hiányzó időszakok, szinkronnapló. | Az egyszerű értékek DataStore-ba, a szinkronnapló és a hiányok Room-táblába |
| H7 | **Kézi bejegyzés:** nincs lépésszáma, és nincs szabály az indulás előtti vagy jövőbeli időpontra. | Csak a km-be számít, a lépésekbe és az aktív napokba nem. Az időpont az indulás és a jelen között legyen. Az űrlap figyelmeztessen: csak akkor add hozzá, ha a telefon nem volt nálad. |
| H8 | **Céldátum:** beállítható, de egyetlen képernyő sem mutatja. | 5. kérdés |
| H9 | **Célba érés utáni lépések:** nincs leírva, meddig fut a szinkron. | 4. kérdés |

### 1.4 Technikai kockázatok

| # | Kockázat | Kezelés |
|---|---|---|
| K1 | A Recording API két hivatalos leírása eltér. Az útmutató szerint a **legutóbbi** (akár megújított) feliratkozás óta olvasható az adat, a referencia szerint a meglévő feliratkozás megismétlése nem csinál semmit. Ha az első igaz, a szinkronkénti `subscribe` adatot veszíthet. | **A legfontosabb telefonos próba:** ismételt `subscribe` után megvannak-e a korábbi lépések |
| K2 | Az induláskori feliratkozás is hibázhat, és előtte nincs adat. | Az „Indulás" csak sikeres feliratkozás után rögzítse az időt; hiba esetén csak kézi bevitellel induljon, ezt kiírva |
| K3 | Ritkán használt appnál a háttérmunka kerete kicsi: „rare" csoportban 10 perc naponta, „restricted" csoportban napi egy futás. | A 9 napos ablakba ez belefér, csak az értesítés késik. A szinkron legyen rövid. |
| K4 | Néhány hónap használat nélkül a rendszer hibernálja az appot: visszavonja az engedélyeket és leállítja a háttérmunkát. | A Beállításokban jelezzük az engedélyek állapotát; megnyitáskor újraütemezés |
| K5 | A Samsung-intent szerepel a Samsung oldalán, de a Samsung szerint a szabályok változhatnak. Fórumbejegyzések szerint nem minden app jelenik meg a listában. | Közvetlen indítás `ActivityNotFoundException` és `SecurityException` kezeléssel, tartalék: az app rendszerbeállításai |
| K6 | B terv: a Health Connect 2026 júniusától eszközfüggő csomagnévhez köti a telefon lépéseit. A régi `android` névre szűrés már nem elég. | Csak akkor foglalkozunk vele, ha a Recording API megbukik |
| K7 | A szenzor és a Recording API eltérően számolhat, ezért szinkron után az élő érték ugorhat. | Megjelenített érték: a szinkronizált és a már kiírt közül a nagyobb |

## 2. Verziók és kompatibilitás

| Elem | Projekt most | SPEC 9. | Értékelés |
|---|---|---|---|
| AGP | 9.3.3 | legalább 9.1.1 | Megfelel. A 37.0-hoz 9.1.1, a 37.1-hez 9.3.1 a minimum. |
| Gradle | 9.5.0 | – | Megfelel, az AGP 9.3 minimuma |
| Kotlin | 2.2.10 | nincs megadva | Lefordul, ez az AGP 9.3 alapértelmezett verziója. A Kotlin saját táblázata viszont csak AGP 8.10-ig és Gradle 8.14-ig jelöli teljesen támogatottnak. |
| compileSdk | 37 (37.0) | 37 | Egyezik, de a SPEC BOM-jához kevés |
| targetSdk / minSdk | 37 / 35 | 37 / 35 | Egyezik |
| Compose BOM | 2026.02.01 (Compose 1.10.4) | 2026.11.01 (Compose 1.13.0) | **Eltér.** A SPEC BOM-ja a mostani compileSdk-val nem fordul le. |

**Két járható út:**

- **A (javasolt):** BOM **2026.09.00** (Compose 1.12.1, Material 3 1.4.0), compileSdk 37.0. Nem kell új SDK-t telepíteni.
- **B:** BOM 2026.11.01 és compileSdk 37.1. Az AGP 9.3.3 ehhez elég, de telepíteni kell az `android-37.1` platformot, és Android Studio Quail 4 (2026.1.4) kell. Ezt nem próbáltam ki.

**Kotlin:** 2.5.0-t javaslok. Hivatalosan AGP 9.4.1-ig és Gradle 9.8.1-ig támogatott, így a mostani AGP és Gradle maradhat. Az AGP-t ezért most ne emeljük 9.5-re, bár a lint ajánlja.

**Kipróbálva** a projekt ideiglenes másolatán, az A úttal és a 3. pont verzióival:

- A debug és az androidTest APK elkészült, a unit teszt lefutott.
- A Room kódgenerálása és sémaexportja működött, a `route.json` bekerült az APK-ba.
- A lint egyetlen helyen jelzett hibát: a próbakódom engedélyellenőrzés nélkül hívta a `subscribe`-ot. A valódi kódban ezt kezelni kell.
- Eszközön semmi nem futott.

## 3. Függőségek

A lista 2026-12-22-én jóváhagyva. A build fájlokba még nincs felvéve.

### Meglévő, marad vagy frissül

| Függőség | Verzió | Miért kell |
|---|---|---|
| `androidx.compose:compose-bom` | 2026.02.01 → **2026.09.00** | Összehangolja a Compose-könyvtárak verzióit. |
| `org.jetbrains.kotlin.plugin.compose` | 2.2.10 → **2.5.0** | A Compose fordítója; a Kotlin verzióját is ez állítja be. |
| `androidx.activity:activity-compose` | 1.13.0 | A Compose-felület indítása és az engedélykérés. |
| `androidx.core:core-ktx` | 1.19.1 | Értesítések és rendszerfunkciók egyszerűbb kezelése. |
| `androidx.lifecycle:lifecycle-runtime-ktx` | 2.11.0 | Szinkron indítása, amikor az app előtérbe kerül. |
| `junit`, `androidx.test.ext:junit`, `espresso-core` | 4.13.2, 1.3.0, 3.7.0 | Unit és eszközös tesztek; az Espresso 3.7.0 a targetSdk 37-hez szükséges minimum. |

### Új

| Függőség | Verzió | Miért kell |
|---|---|---|
| `com.google.android.gms:play-services-fitness` | **21.3.0** | A Recording API. A SPEC 21.2.0-t ír; a 21.3.0-ban külön, csak lépésekre vonatkozó minimumverzió van (`LOCAL_RECORDING_CLIENT_STEPS_MIN_VERSION_CODE`), ezt kell ellenőrizni. |
| `org.jetbrains.kotlinx:kotlinx-coroutines-play-services` | 1.11.0 | A Play services hívásai `suspend` függvényként várhatók be. |
| `androidx.room:room-runtime` | 2.8.5 | A helyi adatbázis. |
| `androidx.room:room-compiler` (KSP) | 2.8.5 | A Room kódjának generálása fordításkor. |
| `androidx.room` Gradle plugin | 2.8.5 | A séma exportálása a migrációs tesztekhez. |
| `com.google.devtools.ksp` plugin | 2.3.16 | A Room fordítóját futtatja. |
| `androidx.datastore:datastore-preferences` | 1.3.0 | A beállítások tárolása. |
| `androidx.work:work-runtime` | 2.12.0 | Az óránkénti háttérszinkron. |
| `androidx.navigation:navigation-compose` | 2.10.2 | A négy fül és az állomáslapok közti navigáció. |
| `androidx.lifecycle:lifecycle-viewmodel-compose` | 2.11.0 | ViewModel elérése a képernyőkből. |
| `androidx.lifecycle:lifecycle-runtime-compose` | 2.11.0 | A `StateFlow` életciklushoz kötött figyelése. |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.13.0 | A `route.json` olvasása és a JSON-mentés; Kotlin 2.2.10-nél maradva 1.9.0 kellene. |
| `org.jetbrains.kotlin.plugin.serialization` | 2.5.0 | A szerializáló kód generálása; a Kotlinnal azonos verzió. |
| `kotlinx-coroutines-test` (teszt) | 1.11.0 | Korutinok tesztelése valódi várakozás nélkül. |
| `androidx.room:room-testing` (eszközös teszt) | 2.8.5 | Migrációs tesztek. |
| `androidx.work:work-testing` (eszközös teszt) | 2.12.0 | A `SyncWorker` tesztelése. |

**Nem kell:** `room-ktx` (nélküle is lefordult), Hilt, Koin, diagram-, térkép- és ikonkönyvtár. A diagramot és a térképet Compose Canvas rajzolja, az ikonok saját vektorok. A Room 3 (3.0.3) is stabil, de új csomagnéven érkezett, és ehhez az apphoz nem látok benne szükséges előnyt.

## 4. A targetSdk 37 hatásai

Mivel a sablon már 37-et céloz, a 36-os célzás változásai is érvényesek.

| Terület | Változás | Hatás |
|---|---|---|
| **Lépésolvasás** | A 17-es változáslistákban nincs lépésszámlálóra, `ACTIVITY_RECOGNITION`-re vagy a Recording API-ra vonatkozó tétel. | Kódmódosítás nem kell, de az A26-on ellenőrizni kell. |
| **WorkManager** | A 17-es listákban nincs új korlátozás. Az Android 16 óta viszont **minden appnál, a targetSdk-tól függetlenül** aktív állapotban is van futásidő-keret, és az előtérben indított, háttérben folytatódó munka is beleszámít. | Rövid szinkron; a leállás okát (`WorkInfo.getStopReason()`) írjuk a szinkronnaplóba. |
| **WorkManager** | Az új `JobDebugInfo` API segít a háttérmunka hibakeresésében. | Nem kötelező. |
| **Értesítések** | 37-es célzásnál szigorúbb a memóriakorlát az **egyedi nézetes** értesítéseknél. | Szabványos értesítést használunk, így nem érint. |
| **Értesítések** | Szigorodtak a háttérből való activity-indítás szabályai (`MODE_BACKGROUND_ACTIVITY_START_ALLOWED` kiváltása). | A koppintás sima, módosíthatatlan `PendingIntent.getActivity` legyen, köztes szolgáltatás vagy receiver nélkül. |
| **Tesztek** | Új `MessageQueue`; a `static final` mezők reflexióval nem módosíthatók. | Espresso legalább 3.7.0 (megvan). Robolectric, ha később kellene, legalább 4.17. |
| **Memória** | Az Android 17 minden appnál korlátozza a memóriát. | A teljes térkép kb. 17 MB kibontva; egyszer töltsük be, ne képernyőnként. |
| **Megosztás** | Az Android 18 megszünteti a megosztott URI-k automatikus engedélyezését. | Az állomáslap megosztásánál már most adjuk meg a `FLAG_GRANT_READ_URI_PERMISSION` jelzőt. |
| **Vissza gomb** (36-tól) | Az `onBackPressed` nem hívódik meg. | Csak a Compose és a Navigation visszakezelését használjuk. |

**Következtetés:** a targetSdk 37 maradhat. A Samsung kiadási listája szerint az A26 (SM-A266B) 2026. október 27-én megkapta az Android 17-et.

## 5. Döntések (2026-12-22)

1. **Compose:** BOM 2026.09.00 és compileSdk 37.0.
2. **Függőségek:** a 3. pont listája jóváhagyva, benne a Kotlin 2.5.0 és a play-services-fitness 21.3.0.
3. **Kezdődátum:** az út mindig az „Indulás" pillanatában kezdődik, múltbeli kezdés nincs.
4. **Célba érés után:** a lépésgyűjtés az új út indításáig vagy az archiválásig folytatódik, az eltelt idő megáll.
5. **Céldátum:** az Út képernyőn jelenik meg, a szükséges napi km-rel.
6. **SPEC:** az 1.2 és 1.3 pont javaslatai bekerültek a SPEC 1.2-be.

## 6. Amit az A26-on kell igazolni

1. Ismételt `subscribe` után is olvashatók a korábbi lépések (K1).
2. Az órás blokkok összege megegyezik az egyben olvasott összeggel (H3).
3. A gyűjtés folytatódik az app bezárása, kényszerített leállítása és a telefon újraindítása után.
4. Az engedély visszavonása és újbóli megadása után mi marad olvasható (E5).
5. Az olvasás `INTERNET` engedély nélkül és repülőgép módban is működik.
6. A Samsung-intent megnyitja a „Soha nem alvó alkalmazások" listát (K5).
7. Egy napos próbán az eltérés legfeljebb 5% egy másik telefonos számlálóhoz képest.

## Források

- Recording API: [útmutató](https://developer.android.com/health-and-fitness/recording-api), [LocalRecordingClient](https://developers.google.com/android/reference/com/google/android/gms/fitness/LocalRecordingClient), [LocalDataReadRequest.Builder](https://developers.google.com/android/reference/com/google/android/gms/fitness/request/LocalDataReadRequest.Builder), [Play services kiadások](https://developers.google.com/android/guides/releases)
- Android 17: [minden app](https://developer.android.com/about/versions/17/behavior-changes-all), [37-es célzás](https://developer.android.com/about/versions/17/behavior-changes-17), [összefoglaló](https://developer.android.com/about/versions/17/summary), [MessageQueue](https://developer.android.com/about/versions/17/changes/messagequeue)
- Android 16: [minden app](https://developer.android.com/about/versions/16/behavior-changes-all), [36-os célzás](https://developer.android.com/about/versions/16/behavior-changes-16)
- Háttér és mentés: [erőforráskeretek](https://developer.android.com/topic/performance/power/power-details), [hibernálás](https://developer.android.com/topic/performance/app-hibernation), [Auto Backup](https://developer.android.com/identity/data/autobackup)
- Build: [AGP és API-szintek](https://developer.android.com/build/releases/about-agp), [AGP 9.3](https://developer.android.com/build/releases/agp-9-3-0-release-notes), [beépített Kotlin](https://developer.android.com/build/migrate-to-built-in-kotlin), [Kotlin-kompatibilitás](https://kotlinlang.org/docs/gradle-configure-project.html)
- Compose: [1.12 bejelentés](https://android-developers.googleblog.com/2026/08/jetpack-compose-august-2026-release.html), [Foundation kiadások](https://developer.android.com/jetpack/androidx/releases/compose-foundation), [BOM-tartalom](https://developer.android.com/develop/ui/compose/bom/bom-mapping)
- Egyéb: [Room 3](https://developer.android.com/jetpack/androidx/releases/room3), [Health Connect lépések](https://developer.android.com/health-and-fitness/health-connect/features/steps), [Samsung háttérkezelés](https://developer.samsung.com/mobile/app-management.html), [Samsung-fórum a hiányzó appokról](https://forum.developer.samsung.com/t/app-not-in-do-not-sleep-list/20672), [A26 kiadások](https://doc.samsungmobile.com/SM-A266B/033194250417/eng.html)
