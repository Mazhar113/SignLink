# preprocess.py
import numpy as np, os, glob, json
from sklearn.preprocessing import LabelEncoder

DATA_DIR = '../data_collection/dataset'
OUT_DIR = '.'
SAMPLE_RATE = 50.0
WINDOW_SEC = 1.2
WINDOW_T = int(WINDOW_SEC * SAMPLE_RATE)

CALIB_PATH = os.path.join(OUT_DIR, 'calibration.json')
if os.path.exists(CALIB_PATH):
    calib = json.load(open(CALIB_PATH))
else:
    calib = {'flex_min':[100,100,100,100,100], 'flex_max':[3800,3800,3800,3800,3800],
             'imu_mean':[0]*6, 'imu_std':[1]*6}

def parse_raw_lines(lines):
    arr = []
    for ln in lines:
        parts = ln.strip().split(',')
        if len(parts) < 12: continue
        try:
            vals = [float(x) for x in parts[1:12]]
            arr.append(vals)
        except:
            continue
    return np.array(arr)

def normalize(seq):
    flex_min = np.array(calib['flex_min']); flex_max = np.array(calib['flex_max'])
    seq[:,0:5] = (seq[:,0:5] - flex_min) / (flex_max - flex_min + 1e-8)
    seq[:,0:5] = np.clip(seq[:,0:5],0,1)
    imu_mean = np.array(calib['imu_mean']); imu_std = np.array(calib['imu_std'])
    seq[:,5:11] = (seq[:,5:11] - imu_mean) / (imu_std + 1e-8)
    return seq

X, y = [], []
files = sorted(glob.glob(os.path.join(DATA_DIR, '*.csv')))
for f in files:
    label = os.path.basename(f).split('_')[0]
    lines = open(f,'r').read().splitlines()
    seq = parse_raw_lines(lines)
    if seq.shape[0] < 10: continue
    step = max(1, int(WINDOW_T/4))
    for start in range(0, max(1, seq.shape[0]-WINDOW_T+1), step):
        win = seq[start:start+WINDOW_T]
        if win.shape[0] != WINDOW_T: continue
        win = normalize(win)
        X.append(win); y.append(label)
X = np.array(X).astype('float32')
print('Built dataset:', X.shape)
le = LabelEncoder(); y_enc = le.fit_transform(y)
np.save(os.path.join(OUT_DIR,'X.npy'), X); np.save(os.path.join(OUT_DIR,'y.npy'), y_enc)
import pickle; pickle.dump(le, open(os.path.join(OUT_DIR,'label_encoder.pkl'),'wb'))
with open(os.path.join(OUT_DIR,'labels.txt'),'w') as f:
    for lbl in le.classes_: f.write(lbl + '\n')
print('Saved processed data and labels.')
