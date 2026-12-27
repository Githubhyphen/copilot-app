package com.yourapp.copilot.car

import android.content.Intent
import androidx.car.app.CarAppService
import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.Session
import androidx.car.app.model.Action
import androidx.car.app.model.CarColor
import androidx.car.app.model.CarIcon
import androidx.car.app.model.MessageTemplate
import androidx.car.app.model.Template
import androidx.car.app.validation.HostValidator
import androidx.core.graphics.drawable.IconCompat

class CopilotCarAppService : CarAppService() {
    override fun createHostValidator(): HostValidator = HostValidator.ALLOW_ALL_HOSTS_VALIDATOR

    override fun onCreateSession(): Session {
        return object : Session() {
            override fun onCreateScreen(intent: Intent): Screen {
                return CopilotHomeScreen(carContext)
            }
        }
    }
}

class CopilotHomeScreen(carContext: CarContext) : Screen(carContext) {
    override fun onGetTemplate(): Template {
        return MessageTemplate.Builder("Copilot ready. Voice and safety monitoring active.")
            .setTitle("Copilot")
            .build()
    }
}

class EmergencyAlertScreen(
    carContext: CarContext,
    private val alertSummary: String,
    private val onCancel: () -> Unit
) : Screen(carContext) {
    override fun onGetTemplate(): Template {
        val icon = CarIcon.Builder(
            IconCompat.createWithResource(carContext, android.R.drawable.ic_dialog_alert)
        ).setTint(CarColor.RED).build()

        val cancelAction = Action.Builder()
            .setTitle("I'm Okay")
            .setOnClickListener {
                onCancel()
                screenManager.pop()
            }
            .build()

        return MessageTemplate.Builder(alertSummary)
            .setTitle("EMERGENCY ALERT")
            .setIcon(icon)
            .addAction(cancelAction)
            .build()
    }
}
