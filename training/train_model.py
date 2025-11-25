# train_model.py
import numpy as np, os, pickle
import tensorflow as tf
from tensorflow.keras import layers, models, callbacks
DATA_DIR = '../preprocess'
X = np.load(os.path.join(DATA_DIR,'X.npy')); y = np.load(os.path.join(DATA_DIR,'y.npy'))
le = pickle.load(open(os.path.join(DATA_DIR,'label_encoder.pkl'),'rb'))
num_classes = len(np.unique(y)); T = X.shape[1]; F = X.shape[2]
from sklearn.model_selection import train_test_split
X_train, X_val, y_train, y_val = train_test_split(X, y, test_size=0.15, random_state=42, stratify=y)
def build_model(T,F,num_classes):
    inp = layers.Input(shape=(T,F)); x = layers.Conv1D(64,5,activation='relu',padding='same')(inp)
    x = layers.MaxPooling1D(2)(x); x = layers.Conv1D(128,3,activation='relu',padding='same')(x)
    x = layers.MaxPooling1D(2)(x); x = layers.GlobalAveragePooling1D()(x)
    x = layers.Dropout(0.4)(x); out = layers.Dense(num_classes, activation='softmax')(x)
    model = models.Model(inp,out); model.compile(optimizer='adam', loss='sparse_categorical_crossentropy', metrics=['accuracy']); return model
model = build_model(T,F,num_classes); model.summary()
chk = callbacks.ModelCheckpoint('model_best.h5', save_best_only=True, monitor='val_accuracy', mode='max'); es = callbacks.EarlyStopping(patience=12, restore_best_weights=True, monitor='val_loss')
model.fit(X_train, y_train, validation_data=(X_val,y_val), epochs=100, batch_size=32, callbacks=[chk,es])
model.save('model_final.h5')
print('Training finished. Model saved.')
