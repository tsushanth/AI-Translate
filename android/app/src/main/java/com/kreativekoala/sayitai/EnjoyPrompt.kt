package com.kreativekoala.sayitai

import android.app.Activity
import android.content.Context
import com.kreativekoala.enjoy.Enjoy

/**
 * App glue for "Enjoying SayIt AI?" (RatingKit-Android `:enjoy`). The module owns eligibility (3 translations on 3 different
 * days, or 5 in total; once per install) and keeps apart from the WhatsNew card (never both in one session).
 *
 * A success is a finished text translation ([recordTranslation]). The question is offered only on the Text screen once that
 * result is on screen and nothing else is open (no full-screen view, no language picker), never while typing, listening or
 * translating.
 *
 * Sink: EmailSink. Nothing is sent to a server: Yes and Skip go nowhere, and a typed "What could be better?" note opens the
 * mail app addressed to support, which the person sends themselves. HttpSink (kreativekoala.llc/api/feedback) needs Play
 * Data safety to declare App activity for this app first, which was not confirmed on 2026-12-19.
 */
object EnjoyPrompt {
    const val SUPPORT_EMAIL = "support@kreativekoala.llc"

    /** Text screen, a moment after a translation result is shown. */
    const val PLACEMENT_AFTER_TRANSLATE = "after_translate"

    /** Delay after the result appears, so the person sees the translation first. */
    const val SHOW_DELAY_MS = 2500L

    fun recordTranslation(context: Context) = Enjoy.recordSuccess(context)

    fun maybeShow(activity: Activity, placement: String): Boolean = Enjoy.maybeShow(activity, placement)

    /** The Activity behind a Compose LocalContext (which may be a ContextWrapper). */
    tailrec fun Context.findActivity(): Activity? = when (this) {
        is Activity -> this
        is android.content.ContextWrapper -> baseContext.findActivity()
        else -> null
    }
}
