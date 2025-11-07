package dev.hyo.martie.util

import android.os.Build

class VRUtilities {
    companion object {

        fun isQuest(): Boolean {
            return (Build.MANUFACTURER.equals(
                "Oculus",
                ignoreCase = true
            ) || Build.MANUFACTURER.equals(
                "Meta",
                ignoreCase = true
            )) && Build.MODEL.contains("Quest")
        }
    }
}
