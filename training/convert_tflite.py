# convert_tflite.py
import tensorflow as tf, numpy as np, os
model = tf.keras.models.load_model('model_best.h5')
X = np.load('../preprocess/X.npy')
def representative_gen():
    for i in range(100):
        idx = np.random.randint(0, X.shape[0])
        sample = X[idx:idx+1].astype('float32')
        yield [sample]
converter = tf.lite.TFLiteConverter.from_keras_model(model)
converter.optimizations = [tf.lite.Optimize.DEFAULT]
converter.representative_dataset = representative_gen
tflite_model = converter.convert()
open('signlink_model.tflite','wb').write(tflite_model)
print('TFLite saved.')
