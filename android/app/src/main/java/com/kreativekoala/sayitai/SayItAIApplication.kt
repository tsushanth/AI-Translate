package com.kreativekoala.sayitai

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SayItAIApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        com.kreativekoala.whatsnew.WhatsNew.init(this)
    }
}
