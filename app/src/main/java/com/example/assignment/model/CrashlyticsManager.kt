package com.example.assignment.model

import android.util.Log
import com.google.firebase.crashlytics.FirebaseCrashlytics

class CrashlyticsManager {
    private val crashlytics = FirebaseCrashlytics.getInstance()

    init {
        crashlytics.isCrashlyticsCollectionEnabled = true
    }

    fun recordNonFatalError() {
        Log.d("CrashlyticsManager", "Recording non-fatal error")

        crashlytics.setCustomKey("screen_name", "CrashlyticsScreen")
        crashlytics.setCustomKey("exception_type", "NullPointerException")
        crashlytics.setCustomKey("test_scenario", "Non-Fatal Test")

        val exception = NullPointerException("Test Non-Fatal Exception")

        crashlytics.recordException(exception)

        Log.d("CrashlyticsManager", "Non-fatal error recorded")
    }
}