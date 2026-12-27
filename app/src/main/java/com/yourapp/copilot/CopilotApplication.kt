package com.yourapp.copilot

import android.app.Application
import com.yourapp.copilot.data.CopilotDatabase

class CopilotApplication : Application() {
    val database: CopilotDatabase by lazy { CopilotDatabase.getInstance(this) }
}
