package com.example.signlink
import android.bluetooth.BluetoothAdapter; import android.bluetooth.BluetoothSocket; import android.content.Context
import android.util.Log; import java.io.BufferedReader; import java.io.InputStreamReader; import java.util.*; import kotlin.concurrent.thread
class BluetoothReader(private val ctx: Context, private val onWindowReady: (FloatArray) -> Unit) {
    private val BT_UUID = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb")
    private val adapter = BluetoothAdapter.getDefaultAdapter()
    private var socket: BluetoothSocket? = null; private var running = true
    private val window = ArrayList<FloatArray>(); private val WINDOW_T = 60; private val FEATURES = 11
    fun startWithDevice(device: java.lang.Object) {
        thread { try {
            val dev = device as android.bluetooth.BluetoothDevice
            socket = dev.createRfcommSocketToServiceRecord(BT_UUID); adapter.cancelDiscovery(); socket?.connect()
            val br = BufferedReader(InputStreamReader(socket!!.inputStream))
            while (running) {
                val line = br.readLine() ?: break
                val parts = line.split(",")
                if (parts.size < 12) continue
                try {
                    val row = FloatArray(FEATURES)
                    for (i in 0 until FEATURES) row[i] = parts[i+1].toFloat()
                    synchronized(window) {
                        window.add(row); if (window.size > WINDOW_T) window.removeAt(0)
                        if (window.size == WINDOW_T) {
                            val flat = FloatArray(WINDOW_T * FEATURES); var idx = 0
                            for (r in window) for (v in r) flat[idx++] = v
                            onWindowReady(flat)
                        }
                    }
                } catch (e: Exception) {}
            }
        } catch (e: Exception) { Log.e("BluetoothReader", "err: ${e.message}") } }
    }
    fun close() { running = false; try { socket?.close() } catch (e: Exception) {} }
}
