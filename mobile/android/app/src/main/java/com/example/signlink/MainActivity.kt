package com.example.signlink
import android.Manifest; import android.bluetooth.BluetoothAdapter; import android.os.Bundle
import android.speech.tts.TextToSpeech; import android.widget.Button; import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts; import androidx.appcompat.app.AppCompatActivity
import java.util.*
class MainActivity : AppCompatActivity() {
    lateinit var btAdapter: BluetoothAdapter; lateinit var tts: TextToSpeech
    lateinit var bluetoothReader: BluetoothReader; lateinit var classifier: TFLiteClassifier
    lateinit var tvLabel: TextView; lateinit var btnCalibrate: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_main)
        tvLabel = findViewById(R.id.tvLabel); btnCalibrate = findViewById(R.id.btnCalibrate)
        btAdapter = BluetoothAdapter.getDefaultAdapter()
        tts = TextToSpeech(this) { status -> if (status == TextToSpeech.SUCCESS) tts.language = Locale.ENGLISH }
        classifier = TFLiteClassifier(this)
        bluetoothReader = BluetoothReader(this) { flat ->
            val (label, prob) = classifier.classify(flat)
            if (prob > 0.70f) {
                runOnUiThread { tvLabel.text = "$label (${String.format("%.0f", prob*100)}%)"
                    tts.speak(label, TextToSpeech.QUEUE_FLUSH, null, "id_${System.currentTimeMillis()}") }
            }
        }
        btnCalibrate.setOnClickListener { CalibrationManager.promptCalibration(this) }
        val pLauncher = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { perms -> }
        pLauncher.launch(arrayOf(Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH, Manifest.permission.RECORD_AUDIO))
        autoPairAndStart()
    }
    private fun autoPairAndStart() {
        val paired = btAdapter.bondedDevices
        val dev = paired.firstOrNull { it.name?.contains("SignLinkGlove") == true }
        if (dev != null) { bluetoothReader.startWithDevice(dev) } else if (paired.isNotEmpty()) { bluetoothReader.startWithDevice(paired.first()) }
    }
    override fun onDestroy() { super.onDestroy(); bluetoothReader.close(); tts.shutdown() }
}
