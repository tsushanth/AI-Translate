package com.kreativekoala.sayitai

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SayItAIApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        com.kreativekoala.whatsnew.WhatsNew.init(this)
        // "Enjoying SayIt AI?" (RatingKit-Android :enjoy): EmailSink, nothing is sent unless the person emails it. See EnjoyPrompt.
        com.kreativekoala.enjoy.Enjoy.init(this, com.kreativekoala.enjoy.Enjoy.Config(appName = getString(R.string.app_name), sink = com.kreativekoala.enjoy.EmailSink(EnjoyPrompt.SUPPORT_EMAIL), replyEmail = EnjoyPrompt.SUPPORT_EMAIL))
    }
}
