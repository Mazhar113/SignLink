# SignLink ✨  
### **AI-Powered Sign Language Translation System**    
![Stars](https://img.shields.io/github/stars/Mazhar113/SignLink?style=flat)  
![Forks](https://img.shields.io/github/forks/Mazhar113/SignLink?style=flat)  
![Issues](https://img.shields.io/github/issues/Mazhar113/SignLink)  
![Last Commit](https://img.shields.io/github/last-commit/Mazhar113/SignLink)  
![Repo Size](https://img.shields.io/github/repo-size/Mazhar113/SignLink)  
![Made with Python](https://img.shields.io/badge/Made%20with-Python-blue?logo=python)  
![Made with Flutter](https://img.shields.io/badge/Made%20with-Flutter-02569B?logo=flutter)  
![TensorFlow](https://img.shields.io/badge/Model-TensorFlow-orange?logo=tensorflow)

---

## 📌 Overview  
**SignLink** is a fully integrated **sign language translation system** built with:

- **Flutter App** → Real-time camera input for gesture detection  
- **Python/TensorFlow/Keras Model** → Predict hand-sign classes  
- **Automated Training Pipeline** → Jupyter/Colab notebook  
- **Backend Scripts** → Dataset management, preprocessing, inference  
- **Firmware / Optional Edge Deployment** → For embedded or offline use  

This repository provides a **complete, ready-to-run pipeline** including model training, inference scripts, app integration structure, and firmware placeholder.

---

## 🎯 Features
✔ Real-time sign language recognition  
✔ TensorFlow/Keras ML model (trainable)  
✔ Lightweight TFLite export  
✔ Flutter application integration  
✔ Dataset preprocessing scripts  
✔ Model evaluation & visualization  
✔ Modular & extendable architecture  
✔ Can run fully **offline**  
✔ Edge-device deployment support  

---


---

## 🚀 Getting Started

### 🔧 Requirements
- Python 3.9+
- TensorFlow 2.10+
- Flutter 3.0+
- OpenCV
- Jupyter/Colab

### 📥 Clone the Repository
```bash
git clone https://github.com/Mazhar113/SignLink
cd SignLink
```

### 📦 Install Python Dependencies
```bash
pip install -r training/requirements.txt
```

### ▶ Run Training Notebook  
Open in Jupyter or Google Colab:

```
training/notebooks/SignLink_Training.ipynb
```

---

## 📱 Running the Flutter App
```bash
cd app
flutter pub get
flutter run
```

---

## 🧠 Model Training Workflow
1. Collect gesture dataset  
2. Clean & normalize frames  
3. Train CNN/LSTM hybrid model  
4. Convert to TensorFlow Lite  
5. Export to app’s model directory  
6. Deploy to Flutter app for real-time inference  

---

## 📦 TFLite Model Export
```bash
python training/scripts/export_tflite.py
```



---

## ⭐ Support  
If you like this project, please **star the repository**!

