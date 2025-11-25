Usage Overview:
1. Flash ESP32 firmware in firmware/ESP32_BLE_Stream.ino
2. Collect data with data_collection/record_signs.py
3. Preprocess with preprocess/preprocess.py (or use Colab notebook)
4. Train with training/train_model.py (requires TF)
5. Convert with training/convert_tflite.py (or use Colab notebook)
6. Place signlink_model.tflite and labels.txt into mobile/android/app/src/main/assets/
7. Open mobile/android in Android Studio and run on device.
