# record_signs.py
import serial, time, os, csv, argparse
from datetime import datetime

parser = argparse.ArgumentParser()
parser.add_argument('--port', required=True, help='Serial port (COMx or /dev/tty...)')
parser.add_argument('--baud', type=int, default=115200)
parser.add_argument('--out', default='dataset')
args = parser.parse_args()

os.makedirs(args.out, exist_ok=True)
ser = serial.Serial(args.port, args.baud, timeout=1)
print("Opened", args.port, "at", args.baud)

def capture(label, duration=2.0, countdown=3):
    print(f"Prepare to record '{label}' in {countdown}s ...")
    for i in range(countdown,0,-1):
        print(i); time.sleep(1)
    print("Recording...")
    t0 = time.time(); rows = []
    while time.time()-t0 < duration:
        try:
            line = ser.readline().decode('utf-8', errors='ignore').strip()
            if line: rows.append(line)
        except Exception as e:
            print("Read error", e)
    if not rows: print("No data captured."); return None
    fname = f"{label}_{datetime.now().strftime('%Y%m%d_%H%M%S')}.csv"
    path = os.path.join(args.out, fname)
    with open(path,'w') as f:
        for r in rows: f.write(r+"\n")
    print("Saved", path); return path

print("Interactive labeling. Type label name and hit Enter. Blank to quit.")
manifest = os.path.join(args.out, 'labels.csv')
with open(manifest,'a', newline='') as mf:
    mw = csv.writer(mf)
    while True:
        lbl = input("Label (or blank to exit): ").strip()
        if lbl == "": break
        try: dur = float(input("Duration secs [2.0]: ") or 2.0)
        except: dur = 2.0
        path = capture(lbl, duration=dur)
        if path: mw.writerow([os.path.basename(path), lbl]); mf.flush()
print("Done. Manifest:", manifest)
