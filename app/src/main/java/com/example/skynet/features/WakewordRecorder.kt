package com.example.skynet.features

import android.app.Activity
import android.os.Bundle

class WakewordRecorder : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Provide UI to record custom wakeword samples. Uses HotwordPersonalizer
    }
}
