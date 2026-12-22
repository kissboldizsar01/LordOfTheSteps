package hu.boldizsar.lordofthesteps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import hu.boldizsar.lordofthesteps.ui.navigation.LordOfTheStepsNavigation
import hu.boldizsar.lordofthesteps.ui.theme.LordOfTheStepsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LordOfTheStepsTheme {
                LordOfTheStepsNavigation()
            }
        }
    }
}
