package com.example.examen_2_moviles_2026_recv00.core

import android.os.Build

object AppConstants {

    const val FCM_LOG_TAG = "PANINI_TICKETS"
    
    object Api {
        /** Emulator reaches host machine at 10.0.2.2; change port to match your API. */
        private const val EMULATOR_URL = "http://10.0.2.2:5232/"
        private const val PHYSICAL_DEVICE_URL = "http://192.168.100.163:5232/"
        /**
         * Automatically selects the base URL according to the device.
         */
        val BASE_URL: String
            get() = if (isEmulator) EMULATOR_URL else PHYSICAL_DEVICE_URL

        /**
         * Logic to detect if the app is running in an emulator.
         */
        private val isEmulator: Boolean
            get() = (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                    || Build.FINGERPRINT.startsWith("generic")
                    || Build.FINGERPRINT.startsWith("unknown")
                    || Build.HARDWARE.contains("goldfish")
                    || Build.HARDWARE.contains("ranchu")
                    || Build.MODEL.contains("google_sdk")
                    || Build.MODEL.contains("Emulator")
                    || Build.MODEL.contains("Android SDK built for x86")
                    || Build.MANUFACTURER.contains("Genymotion")
                    || Build.PRODUCT.contains("sdk_google")
                    || Build.PRODUCT.contains("google_sdk")
                    || Build.PRODUCT.contains("sdk")
                    || Build.PRODUCT.contains("sdk_x86")
                    || Build.PRODUCT.contains("vbox86p")
                    || Build.PRODUCT.contains("emulator")
                    || Build.PRODUCT.contains("simulator")

        object Paths {
            const val AUTH_LOGIN = "auth/login"
            const val TICKETS_LIST = "tickets"
            const val TICKETS_CREATE = "tickets"
            const val TICKETS_UPDATE_PRIORITY = "tickets/{id}/priority"
            const val TICKETS_UPDATE_STATUS = "tickets/{id}/status"
            const val TICKETS_DETAIL = "tickets/{id}"
        }
    }

    object App {
        const val APP_NAME = "Panini Support Tickets"
        const val APP_VERSION = "1.0.0"
    }
}
