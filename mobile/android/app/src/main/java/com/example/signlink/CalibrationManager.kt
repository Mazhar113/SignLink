package com.example.signlink
import android.content.Context; import android.content.SharedPreferences; import android.widget.Toast
object CalibrationManager {
    private const val PREF = "signlink_calib"
    fun promptCalibration(ctx: Context) {
        val prefs: SharedPreferences = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        if (!prefs.contains("flex0_min")) {
            val editor = prefs.edit()
            for (i in 0..4) { editor.putInt("flex${i}_min", 100); editor.putInt("flex${i}_max", 3800) }
            editor.apply()
            Toast.makeText(ctx, "Saved demo calibration (replace with real calibration).", Toast.LENGTH_LONG).show()
        } else { Toast.makeText(ctx, "Calibration already present.", Toast.LENGTH_SHORT).show() }
    }
    fun loadCalibration(ctx: Context): Map<String,Int> {
        val prefs: SharedPreferences = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE); val out = HashMap<String,Int>()
        for (i in 0..4) { out["flex${i}_min"] = prefs.getInt("flex${i}_min", 100); out["flex${i}_max"] = prefs.getInt("flex${i}_max", 3800) }
        return out
    }
}
