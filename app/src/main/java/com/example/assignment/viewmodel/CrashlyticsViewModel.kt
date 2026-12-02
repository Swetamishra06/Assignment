package com.example.assignment.viewmodel

import androidx.lifecycle.ViewModel
import com.example.assignment.model.CrashlyticsManager
import com.google.firebase.crashlytics.FirebaseCrashlytics

class CrashlyticsViewModel : ViewModel() {

    private val crashlyticsManager = CrashlyticsManager()

    //Trigger fatal crash
    fun triggerFatalCrash(){
        val crashlytics = FirebaseCrashlytics.getInstance()
        crashlytics.setCustomKey("screen_name", "CrashlyticsScreen")
        crashlytics.setCustomKey("exception_type", "NullPointerException")
        crashlytics.setCustomKey("test_scenario", "Fatal Test")

        crashlytics.recordException(NullPointerException("Test Fatal Exception"))
        throw NullPointerException("Test Fatal Crash")
    }

    //Trigger non-fatal crash
    fun triggerNonFatalCrash(){
        crashlyticsManager.recordNonFatalError()
    }

}