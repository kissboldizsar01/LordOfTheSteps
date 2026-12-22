package hu.boldizsar.lordofthesteps

import android.content.Context

/**
 * Manual dependency container, created once per process by [LordOfTheStepsApplication].
 *
 * Repositories, the active step source and the sync manager will be exposed from here.
 */
class AppContainer(context: Context) {
    val applicationContext: Context = context.applicationContext
}
