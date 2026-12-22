# Lord of the Steps – részletes specifikáció

Verzió: 1.2 · 2026-12-22 · Platform: Android (Kotlin, Jetpack Compose) · Céltelefon: Samsung Galaxy A26 · Saját, magáncélú használat

## 1. Cél és keretek

Az app a telefon lépésszámlálójából valódi megtett távolságot számol, és ezt egy 2863 km-es, tíz szakaszból álló útvonalon mutatja, Bag Endtől Mount Doomig. A cél a The Conqueror Challenges motivációs élménye egyetlen útvonallal, fiók, szerver és reklám nélkül.

**Alapelvek**

1. Lépés nem veszhet el és nem számolódhat duplán.
2. Nincs állandó értesítés és nincs folyamatosan futó szolgáltatás.
3. Minden adat a telefonon marad. Az appnak nincs `INTERNET` engedélye.
4. Az útvonal adat, nem kód: minden állomás és koordináta a `route.json` fájlban van.
5. Az arculat, az ikonok, az érem, az állomáslapok és a szövegek sajátok. Nem kerül beléjük könyvidézet, filmkép vagy a The Conqueror grafikája. A térkép háttere a felhasználó által adott képből készült (11. pont).

**Nem cél az 1.0-ban:** iOS, felhasználói fiók, csapatok, ranglista, Street View, fizikai érem, fizetés, több útvonal.

## 2. Mit veszünk át a The Conqueror működéséből

| The Conqueror funkció | Nálunk | Megjegyzés |
|---|---|---|
| Útvonaltérkép, a jelölő a távolsággal halad | Igen | A fő képernyő |
| Digitális képeslapok mérföldköveknél | Igen, „állomáslap" | Saját illusztráció és rövid saját szöveg |
| Automatikus szinkron más appokból és eszközökről | Igen | Alapból a telefon lépései, később Health Connect |
| Kézi távolságbevitel, szerkesztés, törlés | Igen | Ha a telefon nem volt nálad |
| Headwind/Tailwind: rövidebb vagy hosszabb cél | Nem | Mindig a teljes, 2863 km-es utat kell megtenni |
| Kezdődátum és időkeret | Igen | Kezdés: mindig az „Indulás" pillanata; céldátum: opcionális |
| Érem a végén | Igen, digitális | Saját tervezésű, az appban |
| Csapat, közösség, faültetés, vásárlás | Nem | Egyszemélyes app |

## 3. Útvonal

Egy valódi kilométer mindig egy útvonal-kilométer. Nincs rövidítés vagy szorzó.

| # | Állomás | Mérföld | Km a kezdettől | Szakasz km | Össz. % |
|---|---|---|---|---|---|
| 0 | Bag End | 0 | 0,0 | – | 0,0 |
| 1 | Bree | 135 | 217,3 | 217,3 | 7,6 |
| 2 | Weathertop | 240 | 386,2 | 168,9 | 13,5 |
| 3 | Rivendell | 458 | 737,1 | 350,9 | 25,7 |
| 4 | Caradhras | 750 | 1207,0 | 469,9 | 42,2 |
| 5 | Moria | 798 | 1284,3 | 77,3 | 44,9 |
| 6 | Lothlórien | 920 | 1480,6 | 196,3 | 51,7 |
| 7 | Rauros | 1309 | 2106,6 | 626,0 | 73,6 |
| 8 | Dead Marshes | 1411 | 2270,8 | 164,2 | 79,3 |
| 9 | Cirith Ungol | 1613 | 2595,9 | 325,1 | 90,7 |
| 10 | Mount Doom | 1779 | 2863,0 | 267,1 | 100,0 |

**Honnan vannak a számok?** Minden érték egyetlen, egységes forrásból jön: az Eowyn Challenge mérföldkőlistáiból, amelyeket Karen Wynn Fonstad, a *The Atlas of Middle-earth* szerzője állított össze a történet alapján.

| Állomás | Pontosan mi számít elértnek | Hely a listában |
|---|---|---|
| Bree | The Prancing Pony | Bag Endtől 135 |
| Weathertop | A domb teteje | Bag Endtől 240 |
| Rivendell | Megérkezés | Bag Endtől 458 |
| Caradhras | A hágó legmagasabb elért pontja | Rivendelltől 292 |
| Moria | Nyugati kapu | Rivendelltől 340 |
| Lothlórien | Caras Galadhon | Rivendelltől 462 |
| Rauros | A vízesés | Lothlórientől 389 |
| Dead Marshes | Belépés a mocsárba | Raurostól 102 |
| Cirith Ungol | A torony | Raurostól 304 |
| Mount Doom | Az út vége | Raurostól 470 |

- Tolkien nem adott meg minden szakaszra pontos távolságot, ezért ezek az atlasz alapján készült becslések. Más összesítések egyes köztes pontokra eltérő értéket adnak (Cirith Ungolra például 2675 km-t), de az összhossz ott is kb. 2863 km.
- A lista tartalmazza a kitérőket is: a Caradhrasról való visszafordulást, a Black Gate-et és Minas Morgult.
- Átváltás: 1 mérföld = 1,609344 km, egy tizedesre kerekítve.

**Meddig tart?** Kb. 3,8 millió lépés 75 cm-es lépéshosszal.

| Napi átlag | Lépés naponta | A teljes út |
|---|---|---|
| 4 km | kb. 5300 | 716 nap |
| 6 km | 8000 | 478 nap |
| 8 km | kb. 10 700 | 358 nap |
| 10 km | kb. 13 300 | 287 nap |

## 4. Számítási modell

### 4.1 Lépésből távolság

- `valódi_m = lépés × lépéshossz_m`
- Kezdő lépéshossz: `testmagasság × 0,415`. Ez közelítés, ezért a beállításokban felülírható.
- Kalibrálás: ismert távolság (pl. 400 m-es futópálya) lesétálása után `távolság / lépésszám`. Elfogadott tartomány: 0,40–1,20 m.
- A lépéshossz minden tárolt órához külön mentődik. Ha később módosítod, a múlt nem változik.

### 4.2 Összesített valódi távolság

`valódi_össz = Σ(lépésblokkok távolsága) + Σ(kézi bejegyzések)`

Mindig az adatbázisból számoljuk újra; külön futó összeget nem tárolunk, mert az elcsúszhat.

### 4.3 Útvonal-km

`útvonal_km = min(valódi_km, 2863,0)`. A célon túl megtett táv megmarad az adatbázisban, de a haladást nem növeli.

Célba érés után a lépésgyűjtés az új út indításáig vagy az archiválásig folytatódik; az eltelt idő a célba éréskor megáll.

### 4.4 Hely az útvonalon

1. Keresd meg azt az `s` szakaszt, ahol `wp[s].km ≤ útvonal_km < wp[s+1].km`. Pontosan az állomás km-énél az állomás már elért; az összehasonlítás 1 mm-es tűréssel történik a lebegőpontos hiba miatt.
2. `arány = (útvonal_km − wp[s].km) / (wp[s+1].km − wp[s].km)`
3. A jelölő a szakasz rajzolt görbéjén a hossz `arány` részénél áll.

A rajzolt hossz és a km szakaszonként eltérő arányú. Ezért tilos a teljes görbén egyben számolni.

**Kötelező tesztértékek**

| Valódi km | Útvonal km | Szakasz | Arány | Következőig | Hátra | Össz. |
|---|---|---|---|---|---|---|
| 0 | 0,0 | Bag End → Bree | 0,0000 | 217,3 | 2863,0 | 0,0% |
| 217,3 | 217,3 | Bree → Weathertop | 0,0000 | 168,9 | 2645,7 | 7,6% |
| 1000 | 1000,0 | Rivendell → Caradhras | 0,5595 | 207,0 | 1863,0 | 34,9% |
| 2300 | 2300,0 | Dead Marshes → Cirith Ungol | 0,0898 | 295,9 | 563,0 | 80,3% |
| 3000 | 2863,0 | befejezve | – | – | 0,0 | 100,0% |

### 4.5 Érkezési idő egy állomásra

- Rendezd időrendbe a lépésblokkokat és a kézi bejegyzéseket, és add össze őket.
- Abban az elemben, amelyik átlépi az állomás km-ét, lineárisan interpolálj a kezdete és vége között. Kézi bejegyzésnél az érkezés a bejegyzés időpontja.
- Folyamatban lévő óránál az `endAt` az olvasás ideje, így érkezés nem eshet a jövőbe. Az érkezési idő az óra lezárásáig pontosodhat; emiatt új értesítés nem megy ki.
- Az érkezések **levezetett adatok**: kézi bejegyzés törlése vagy módosítása után újraszámolódnak. Ha egy állomás emiatt visszazárul, az értesítési jelölése is törlődik.

## 5. Lépésszámlálás

### 5.1 Választott megoldás

Alapforrás: **Recording API on mobile** (`LocalRecordingClient`, Google Play services). Külön szolgáltatás és Google-fiók nélkül, a háttérben gyűjti a lépéseket, a telefonon tárolja őket, és legfeljebb 10 napra visszamenőleg olvasható.

| Lehetőség | Előny | Hátrány | Döntés |
|---|---|---|---|
| Recording API | Akkukímélő, háttérben gyűjt, egy engedély | Play services kell, 10 napos megőrzés | **Alapforrás** |
| Health Connect | Android 14-től (SDK extension 20) saját telefonos számláló | Több engedély, a háttérolvasás külön engedély | **B terv**, ha a Recording API az A26-on nem megbízható |
| `TYPE_STEP_COUNTER` szenzor | Azonnali visszajelzés | Újraindításkor nullázódik, háttérhez állandó szolgáltatás kellene | Csak élő kijelzés nyitott appnál |
| Google Fit API | – | Kivezetés alatt | Nem használjuk |

### 5.2 Szinkron algoritmus

**Mikor fut:** app előtérbe kerülésekor, lehúzásos frissítésre, és óránként WorkManagerrel. Egyszerre csak egy szinkron futhat (`Mutex`).

1. Ellenőrizd az engedélyt és a Play services verzióját (`LOCAL_RECORDING_CLIENT_STEPS_MIN_VERSION_CODE`). Hiba esetén állítsd be a megfelelő állapotot, de a meglévő adatot ne töröld.
2. Hívd meg a `subscribe(TYPE_STEP_COUNT_DELTA)` műveletet. Soha ne hívj `unsubscribe`-ot szinkron közben, mert utána a gyűjtött adat nem olvasható.
3. Olvasási ablak kezdete: `max(út kezdete, utolsó sikeres szinkron − 24 óra, most − 9 nap)`, egész órára lefelé kerekítve. Az út kezdeténél korábbra nem mehet.
4. Ha az ablak az út kezdetével indul, az első töredékórát külön kérésben olvasd (`út kezdete → következő egész óra`), utána órás `bucketByTime` jöjjön. A tartományok ezredmásodpercben sem fedhetik egymást, mert a kérés kezdete és vége is beleértendő.
5. Minden órát `upsert`-tel ments, `startAt` egyedi kulccsal: `új lépés = max(tárolt, olvasott)`. Így az ismételt olvasás nem dupláz, a csonka olvasás nem csökkent.
6. Új blokknál rögzítsd az aktuális lépéshosszt; meglévőnél a tárolt lépéshosszal számold újra a távolságot.
7. Számold ki az állomások elérését, küldd el az értesítéseket, és csak ezután mentsd a `lastSuccessfulSync` értéket.

**24 órás átfedés:** a szolgáltatás késve is írhat be lépéseket.
**9 nap 10 helyett:** az ablak szélén lévő adat olvasás közben is lejárhat.
**Ha 9 napnál tovább nem fut szinkron:** az olvasási ablak már nem fedi le a teljes kiesést, ezért az app jelezze, melyik időszak hiányzik, és ajánlja fel a kézi pótlást.

### 5.3 Élő kijelzés

Nyitott térképnél a `TYPE_STEP_COUNTER` a legutóbbi szinkron óta megtett lépéseket mutatja. Ez csak kijelzés, sosem kerül adatbázisba. Az élő adat és a szinkron miatt a jelölő egy megnyitáson belül nem mozdulhat visszafelé: a szinkronizált és a már kiírt érték közül a nagyobb látszik. Kézi bejegyzés törlése vagy szerkesztése után visszamehet.

### 5.4 Samsung Galaxy A26

- A lépéseket a Play services gyűjti, nem az app. Ha a One UI elaltatja az appot, a lépések nem vesznek el, csak a szinkron és az értesítés késik.
- A One UI a ritkán használt appokat automatikusan alvó vagy mélyalvó listára teheti; a mélyalvó app csak megnyitáskor fut. Ezért az appot fel kell venni a **Soha nem alvó alkalmazások** közé (Beállítások → Akkumulátor → Háttérhasználat korlátozása; a menünevek One UI-verziónként eltérhetnek).
- Az első indítás és a Beállítások gombbal nyissa meg ezt a listát. A Samsung által dokumentált intent: action `com.samsung.android.sm.ACTION_OPEN_CHECKABLE_LISTACTIVITY`, package `com.samsung.android.lool`, `activity_type = 2`. Ha nem indítható, az app rendszerbeállításai nyíljanak meg.
- A Samsung kiadási listája szerint az A26 (SM-A266B) 2026. október 27-én megkapta az Android 17-et. A tényleges verzió: Beállítások → A telefonról → Szoftverinformációk.

### 5.5 Szélső esetek

| Helyzet | Elvárt viselkedés |
|---|---|
| Telefon újraindul | Nincs teendő, a következő szinkron pótol |
| App kényszerített leállítása | A háttérmunka áll; megnyitáskor 10 napig visszamenőleg pótol |
| Engedély visszavonása | Sáv a térképen „Lépések engedélyezése" gombbal, kézi bevitel működik. A visszavonás a feliratkozást is törli, ezért újraengedélyezéskor azonnal fel kell iratkozni, jelezni a kiesett időszakot és felajánlani a kézi pótlást |
| Nincs vagy régi Play services | Magyarázat és frissítés gomb, kézi bevitel működik |
| Időzóna- vagy óraátállítás | Tárolás UTC-ben, napi bontás helyi idő szerint |
| Rendszeróra visszaállítása | Jövőbeli blokkot ne ments; a szinkronablak vége mindig a jelen |
| Egy szinkron több állomást is elér | Mindegyik megnyílik, egy összevont értesítés megy ki |
| Emulátor | Nincs valódi lépés, `FakeStepSource` kell |

## 6. Képernyők

Alsó navigáció: **Térkép · Út · Állomások · Idő**. A beállítások a Térkép jobb felső ikonjáról érhetők el.

### 6.1 Térkép (kezdőképernyő)

- Háttér: `map_background.webp` (2400×1800, fekvő, 4:3). A koordináták 0–1 közé normalizáltak.
- **Kezdőnézet álló telefonon:** a kép magasságra tölti ki a területet, és a jelölőre van középre igazítva, a térkép szélénél megállítva. A teljes útvonal egy „Teljes térkép" gombbal vagy kicsinyítéssel látható.
- **Fekvő tájolás:** a teljes térkép egyben látszik.
- **Megtett út:** folytonos, színes. **Hátralévő út:** szürke. Mindkettő fehér szegéllyel, hogy minden háttéren látsszon.
- **Állomások három állapota:** elért (színes, pipa) · következő (kiemelt gyűrű) · zárolt (szürke, lakat).
- Zárolt állomásra koppintva: név, hátralévő km, és hogy a lap érkezéskor nyílik. Elértnél az állomáslap jelenik meg.
- Kétujjas nagyítás a teljes térképtől a magasságra illesztett méret 2,5-szereséig, húzás korlátokkal, dupla koppintás nagyít, „Hol vagyok?" gomb a jelölőre ugrik.
- A vonal, a jelölő és a felirat mérete dp-ben állandó, nagyításkor nem vastagszik.
- Megnyitáskor a jelölő a legutóbb látott helyről animálva halad az újra (legfeljebb 1,5 mp).
- Alsó kártya: következő állomás, hátralévő km, szakasz százaléka, mai lépések és km.
- A feliratokat az app rajzolja, hogy nagyításkor élesek maradjanak. Ütközéskor a következő állomás felirata élvez elsőbbséget. A Caradhras–Moria párosra külön figyelni kell, mert a térképen nagyon közel vannak.

### 6.2 Út (Journey)

- Nagy százalékkijelző, alatta: **megtett km · hátralévő km · teljes km**.
- Összes lépés.
- Oszlopdiagram: utolsó 7 vagy 30 nap napi km-e.
- Napi átlag és legjobb nap.
- Várható érkezés az utolsó 14 nap átlagából. 3 napnál kevesebb adatnál: „Még gyűjtöm az adatokat".
- Kézi bejegyzések listája, hozzáadás, szerkesztés, törlés megerősítéssel.
- A kézi bejegyzés csak a km-be számít, a lépésekbe és az aktív napokba nem. Időpontja az indulás és a jelen közé eshet. Az űrlap figyelmeztet: csak akkor add hozzá, ha a telefon nem volt nálad.
- Ha van céldátum: a dátum és a tartásához szükséges napi km.

### 6.3 Állomások (Waypointok)

- Felül: mennyi van a következő állomásig (km, becsült lépés, becsült nap).
- Lista mind a 11 ponttal: állapot, km a kezdettől, szakasz **kezdő dátuma** és **befejező dátuma**, zároltnál hátralévő km.
- Részletek: állomáslap, érkezés napja és ideje, szakasz lépései.

### 6.4 Idő (Time)

- **Teljes eltelt idő** az indulás óta, napban és órában. Befejezés után megáll.
- **Aktív napok:** ahol legalább 1000 lépés volt.
- Szakaszonként: kezdés, befejezés, eltelt idő, átlag km/nap. A folyamatban lévő szakasz ideje élőben nő.
- Leggyorsabb és leghosszabb ideig tartó szakasz kiemelve, legalább két befejezett szakasznál.

### 6.5 Állomáslap és érem

- Teljes képernyős lap: saját illusztráció, állomás neve, érkezés dátuma, 2–3 mondatos saját szöveg a tájról és a teljesítményről.
- Megosztás képként a rendszer megosztólapján.
- Mount Doomnál záróképernyő: digitális érem, teljes idő, összes lépés, összesítés, megosztás, új út indítása. A régi út archiválódik.

### 6.6 Első indítás

1. Rövid bemutatás, a teljes táv és a várható időtartam.
2. Testmagasság vagy közvetlen lépéshossz.
3. Mozgásérzékelési engedély, előtte magyarázat.
4. Értesítési engedély, kihagyható.
5. „Soha nem alvó alkalmazások" beállítása, kihagyható.
6. „Indulás": ekkor rögzül a kezdőidőpont. Az indulás előtti lépések nem számítanak. A kezdőidőpont csak sikeres feliratkozás után rögzül; ha a feliratkozás nem sikerül, az út ezt jelezve, csak kézi bevitellel indítható.

### 6.7 Beállítások

Lépéshossz és kalibrálás · értesítések típusonként · csendes órák · céldátum · világos/sötét téma · mentés és visszatöltés JSON fájlból · engedélyek állapota · utolsó szinkron ideje · út újrakezdése kétlépcsős megerősítéssel.

## 7. Értesítések

| Típus | Mikor | Alapból |
|---|---|---|
| Állomás elérve | Szinkron új elért állomást talál | Be |
| Közeledsz | 10 km-en belül a következő állomás, szakaszonként egyszer | Be |
| Heti összegzés | Vasárnap este | Ki |
| Lépj ki egy sétára | 3 napja nincs 1000 lépéses nap | Ki |

- Külön csatorna: `waypoints` (magas) és `updates` (alap).
- Koppintásra az adott állomáslap nyílik.
- Csendes órákban (alap: 22:00–07:00) nem küldünk; a `notifiedAt` üresen marad, így a következő futás pótolja.
- Kikapcsolt értesítéstípusnál vagy hiányzó engedélynél az esemény kezeltnek számít, később nem pótoljuk. Pótlás csak csendes óra miatt van.
- „Közeledsz" nem megy ki olyan állomásról, amelyet már elértél.
- Az óránkénti háttérmunka miatt az értesítés késhet, energiatakarékos módban egy óránál többet is. A pontos érkezési időt ettől függetlenül a 4.5 szerint számoljuk.

## 8. Adatmodell (Room)

| Tábla | Mezők |
|---|---|
| `journey` | `id`, `startedAt`, `targetDate?`, `finishedAt?`, `archived` |
| `step_bucket` | `id`, `journeyId`, `startAt`, `endAt`, `steps`, `strideM`, `distanceM`, `source`; egyedi: `journeyId + startAt` |
| `manual_entry` | `id`, `journeyId`, `occurredAt`, `distanceM`, `activityType`, `note?` |
| `waypoint_state` | `journeyId`, `waypointId`, `reachedAt?`, `notifiedAt?`, `approachNotifiedAt?`, `openedAt?` |
| `sync_log` | `id`, `ranAt`, `windowStart`, `windowEnd`, `bucketsRead`, `bucketsChanged`, `stopReason?`, `error?`; legfeljebb 50 sor |
| `missing_period` | `id`, `journeyId`, `startAt`, `endAt`, `resolvedAt?` |

- Beállítások: DataStore (`strideM`, `lastSuccessfulSync`, értesítési kapcsolók, csendes órák, téma, `lastSeenRouteKm`, `heightCm`, `onboardingDone`, `lastWeeklySummaryAt`, `lastWalkReminderAt`).
- Időpontok: epoch ezredmásodperc UTC-ben. Távolság: méter, `Double`.
- A séma exportálva; minden változáshoz migráció és migrációs teszt.

## 9. Architektúra

Egy modul, három réteg:

```
hu.boldizsar.lordofthesteps
├─ domain/     tiszta Kotlin: RouteEngine, ArrivalCalculator, StatsCalculator, modellek
├─ data/       Room, DataStore, RouteLoader, StepSource-ok, SyncManager, repositoryk
├─ work/       SyncWorker, NotificationHelper
├─ ui/         map, journey, waypoints, time, card, onboarding, settings, theme
└─ AppContainer.kt   kézi függőségátadás
```

- A `domain` nem importálhat `android.*` csomagot, így sima JUnittal tesztelhető.
- Kulcsinterfész:

```kotlin
interface StepSource {
    val id: String
    suspend fun availability(): StepAvailability
    suspend fun startRecording()
    suspend fun readHourly(from: Instant, to: Instant): List<StepReading>
}
```

- Egyszerre pontosan **egy** aktív forrás lehet. A forrásváltás egész óránál történik; két forrás ugyanarra az időre sosem adódik össze.
- UI: ViewModel + `StateFlow`, egyirányú adatfolyam.

### Technológia

| Elem | Választás |
|---|---|
| minSdk | 35 (Android 15); az A26-nál régebbi rendszert nem kell támogatni |
| targetSdk | 37 (Android 17), ha a 0. fázis nem talál akadályt; különben 36 |
| compileSdk | 37.0, mert a Compose 1.12 ezt és legalább AGP 9.1.1-et kér. A Compose 1.13 (BOM 2026.11.01) már 37.1-et kérne |
| Kotlin | 2.5.0 |
| UI | Compose BOM 2026.09.00, Material 3, Navigation Compose |
| Lépések | `com.google.android.gms:play-services-fitness:21.3.0` |
| Tárolás | Room (KSP), DataStore |
| Háttér | WorkManager |
| JSON | kotlinx.serialization |
| Teszt | JUnit, coroutines-test, Room in-memory, Compose UI-teszt |

A verziók 2026 decemberi állapotok. Ha az Android Studio sablonja újabb, egymással kompatibilis készletet ad, az az irányadó. A pontos, jóváhagyott függőséglista: `docs/PLAN.md` 3. pont.

### Engedélyek

`ACTIVITY_RECOGNITION` és `POST_NOTIFICATIONS`. A könyvtárak által behúzott `INTERNET` engedélyt a manifestben `tools:node="remove"` távolítsa el; ellenőrizni kell, hogy a lépésolvasás így is működik. A WorkManager további engedélyeket hoz (`WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE`); ezek közül a `FOREGROUND_SERVICE`-t szintén el kell távolítani.

A felhőmentés és az eszközök közti átvitel ki van kapcsolva (`allowBackup="false"` és `data_extraction_rules.xml`), mentés csak a saját JSON-fájlba készül.

## 10. Megjelenés

- **Hangulat:** útinapló, meleg papírszínű kártyák, nyugodt felület a világos térkép körül.
- **Színek:** megtett út `#187A70`, hátralévő út `#7D7A76`, jelölő `#E89628`, papír `#FAF5E8`, tinta `#3E322A`. A színek a témában legyenek, ne a képernyőkben.
- **Betű:** címekhez szabad licencű serif, például Literata; adatokhoz a rendszer betűtípusa.
- **Érem és ikonok:** saját forma: iránytű, ösvény, hegygerinc.
- **Akadálymentesség:** az állapotot szín mellett ikon is jelölje, érintési cél legalább 48 dp, 200%-os betűméretnél is használható, a térkép állása képernyőolvasónak szövegként is elérhető.

## 11. Térkép

- A háttér az általad feltöltött 600×450 képpontos képből készült. Lekerült róla a ráégetett piros vonal és az útvonal menti feliratok, mert ezeket az app rajzolja; utána négyszeresére lett nagyítva.
- A `route.json` pontjai az eredeti piros vonalat követik. A vonal két felirat alatt megszakadt (Moria és Dead Marshes), itt a két vége össze van kötve.
- **Becsült pontok:** Bree, Caradhras és Rauros nem szerepelt felirattal a képen. Bree az észak–déli és a kelet–nyugati út kereszteződésében, Rauros a Nen Hithoel tó déli végén, Caradhras pedig a Rivendell–Moria szakasz km-arányos pontján van. A debug útvonal-szerkesztővel igazíthatók.
- **Korlát:** a kis eredeti miatt erős nagyításnál a háttér lágy marad, a vonal és a feliratok viszont élesek. Nagyobb, azonos kivágású kép kódmódosítás nélkül becserélhető.
- **Láthatóság:** a kép eredete és felhasználási feltétele nem ismert. Magáncélú appnál a saját telefonodon marad, de nyilvános GitHub-repóba ne kerüljön: a `.gitignore` zárja ki, vagy legyen privát a repó.

## 12. Hibakereső eszközök (csak debug build)

- Lépések hozzáadása: +1000, +10 000, egyéni; tetszőleges időpontra. Csak `FakeStepSource`-ból, külön debug adatbázisba, hogy a hamis érték ne fedje el a valódit.
- Ugrás a következő állomás elé 1 km-re.
- Azonnali szinkron, értesítés próbája, csendes órák figyelmen kívül hagyása.
- Szinkronnapló: utolsó 50 futás ideje, ablaka, olvasott és módosított blokkok száma, hiba.
- Útvonal-szerkesztő: pontok húzása a térképen, JSON másolása vágólapra.

## 13. Elfogadási kritériumok az 1.0-hoz

1. Egynapos próbán az app lépésszáma 5%-on belül egyezik ugyanarra az időszakra egy másik, telefonos lépésszámlálóéval.
2. Tízszer egymás után indított szinkron ugyanazt az összeget adja.
3. Az app bezárása és a telefon újraindítása után sem vész el lépés.
4. A 4.4 összes tesztértéke automatizált tesztben teljesül.
5. Minden állomásról legfeljebb egy értesítés jön, kivéve ha törlés miatt visszazárult és újra elérted.
6. Repülőgép módban minden funkció működik.
7. A térkép nagyítása és húzása akadásmentes a saját telefonodon.
8. Mentés, újratelepítés és visszatöltés után az állapot azonos.

## 14. Rögzített döntések

| Kérdés | Döntés |
|---|---|
| Név | Lord of the Steps |
| Teljes táv | 2863 km, rövidítés nélkül |
| Állomások távolsága | Eowyn Challenge / Fonstad-mérföldkövek |
| Telefon | Samsung Galaxy A26 |
| Okosóra | Nincs, nem kell támogatni |
| Terjesztés | Csak saját telefon, aláírt APK |
| Az app nyelve | Magyar, a helynevek angolul |

## Források

- The Conqueror súgó, távolság rögzítése: https://help.theconqueror.events/en/articles/1980312-post-a-distance-to-a-conqueror-challenge
- Fő szakaszok: https://mizkit.com/walk-to-rivendell/
- Mérföldkövek: https://visibleprocrastinations.wordpress.com/2018/08/14/the-walk-to-rivendell-rivendell-to-lothlorien/ és https://visibleprocrastinations.wordpress.com/2019/11/06/the-walk-to-rivendell-rauros-to-mt-doom-the-journey-of-frodo-and-sam/
- Bag End–Rivendell mérföldkövek: https://visibleprocrastinations.wordpress.com/2018/01/25/the-walk-to-rivendell-bag-end-to-rivendell-458-miles/
- Samsung háttérkezelés: https://developer.samsung.com/mobile/app-management.html
- A26 szoftverkiadások: https://doc.samsungmobile.com/SM-A266B/033194250417/eng.html
- Recording API: https://developer.android.com/health-and-fitness/recording-api
- Health Connect lépések: https://developer.android.com/health-and-fitness/health-connect/features/steps
- Compose 1.12 követelményei: https://android-developers.googleblog.com/2026/08/jetpack-compose-august-2026-release.html
