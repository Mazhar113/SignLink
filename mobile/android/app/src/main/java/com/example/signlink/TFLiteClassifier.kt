package com.example.signlink
import android.content.Context; import org.tensorflow.lite.Interpreter; import java.nio.MappedByteBuffer; import java.nio.channels.FileChannel; import java.io.FileInputStream
class TFLiteClassifier(val ctx: Context) {
    private var interpreter: Interpreter; private var inputShape: IntArray = intArrayOf(); private val labelList: List<String>
    init {
        labelList = ctx.assets.open("labels.txt").bufferedReader().readLines()
        val model = loadModelFile("signlink_model.tflite")
        interpreter = Interpreter(model)
        val dims = interpreter.getInputTensor(0).shape(); inputShape = dims.toIntArray()
    }
    private fun loadModelFile(fname: String): MappedByteBuffer {
        val fileDescriptor = ctx.assets.openFd(fname); val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val channel = inputStream.channel; val start = fileDescriptor.startOffset; val length = fileDescriptor.declaredLength
        return channel.map(FileChannel.MapMode.READ_ONLY, start, length)
    }
    fun classify(flatWindow: FloatArray): Pair<String, Float> {
        val T = inputShape[1]; val F = inputShape[2]
        val input = Array(1) { Array(T) { FloatArray(F) } }; var idx = 0
        for (i in 0 until T) for (j in 0 until F) input[0][i][j] = flatWindow[idx++]
        val output = Array(1) { FloatArray(labelList.size) }; interpreter.run(input, output)
        val probs = output[0]; var bestIdx = 0
        for (i in probs.indices) if (probs[i] > probs[bestIdx]) bestIdx = i
        return Pair(labelList[bestIdx], probs[bestIdx])
    }
}
