// ESP32_BLE_Stream.ino
#include <Wire.h>
#include "BluetoothSerial.h"
#include "MPU6050_light.h"

BluetoothSerial SerialBT;
MPU6050 mpu(Wire);

const int FLEX_PINS[5] = {34, 35, 32, 33, 25};
const int SEND_INTERVAL_MS = 20; // 50 Hz
unsigned long lastSend = 0;

void setup() {
  Serial.begin(115200);
  SerialBT.begin("SignLinkGlove");
  Wire.begin();
  byte status = mpu.begin();
  Serial.println("MPU init status: " + String(status));
  delay(100);
  for (int i=0;i<5;i++) pinMode(FLEX_PINS[i], INPUT);
}

void loop() {
  mpu.update();
  unsigned long now = millis();
  if (now - lastSend >= SEND_INTERVAL_MS) {
    lastSend = now;
    int flexVals[5];
    for (int i=0;i<5;i++) flexVals[i] = analogRead(FLEX_PINS[i]);
    String line = String(now);
    for (int i=0;i<5;i++) line += "," + String(flexVals[i]);
    line += "," + String(mpu.getAccX(),6) + "," + String(mpu.getAccY(),6) + "," + String(mpu.getAccZ(),6);
    line += "," + String(mpu.getGyX(),6) + "," + String(mpu.getGyY(),6) + "," + String(mpu.getGyZ(),6);
    SerialBT.println(line);
    Serial.println(line);
  }
}
