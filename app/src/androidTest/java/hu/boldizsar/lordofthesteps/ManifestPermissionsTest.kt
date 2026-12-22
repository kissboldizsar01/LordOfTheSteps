package hu.boldizsar.lordofthesteps

import android.Manifest
import android.content.pm.PackageManager
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertFalse
import org.junit.Test
import org.junit.runner.RunWith

/** Guards against a library bringing in a forbidden permission through manifest merging. */
@RunWith(AndroidJUnit4::class)
class ManifestPermissionsTest {
    @Test
    fun forbiddenPermissionsAreNotRequested() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val requested = context.packageManager
            .getPackageInfo(context.packageName, PackageManager.GET_PERMISSIONS)
            .requestedPermissions.orEmpty().toList()

        assertFalse(Manifest.permission.INTERNET in requested)
        assertFalse(Manifest.permission.FOREGROUND_SERVICE in requested)
    }
}
