package hu.boldizsar.lordofthesteps

import androidx.annotation.StringRes
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private fun text(@StringRes id: Int) = rule.activity.getString(id)

    private fun tab(@StringRes label: Int) = rule.onNode(hasText(text(label)) and isSelectable())

    @Test
    fun startsOnMap() {
        tab(R.string.map_title).assertIsSelected()
        rule.onNodeWithText(text(R.string.map_placeholder)).assertIsDisplayed()
    }

    @Test
    fun everyTabOpensItsScreen() {
        listOf(
            R.string.journey_title to R.string.journey_placeholder,
            R.string.waypoints_title to R.string.waypoints_placeholder,
            R.string.time_title to R.string.time_placeholder,
            R.string.map_title to R.string.map_placeholder,
        ).forEach { (label, content) ->
            tab(label).performClick()
            tab(label).assertIsSelected()
            rule.onNodeWithText(text(content)).assertIsDisplayed()
        }
    }

    @Test
    fun settingsOpensFromMapAndReturns() {
        rule.onNodeWithContentDescription(text(R.string.settings_title)).performClick()
        rule.onNodeWithText(text(R.string.settings_placeholder)).assertIsDisplayed()
        tab(R.string.map_title).assertDoesNotExist()

        rule.onNodeWithContentDescription(text(R.string.action_back)).performClick()
        rule.onNodeWithText(text(R.string.map_placeholder)).assertIsDisplayed()
    }
}
