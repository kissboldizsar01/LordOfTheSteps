package hu.boldizsar.lordofthesteps

import android.app.Application

class LordOfTheStepsApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
