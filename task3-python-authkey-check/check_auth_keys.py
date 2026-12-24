import json
import re
from datetime import date, datetime

EXPIRY_DAYS = 25

with open("input.json", "r") as file:
    data = json.load(file)

today = date.today()
results = []

for name, value in data.items():
    match = re.fullmatch(r"authKey(\d+)", name)
    if not match:
        continue
    created_str = data.get(f"authKey{match.group(1)}CreatedOn")
    if not created_str:
        continue
    created = datetime.strptime(created_str, "%d-%m-%Y").date()
    age_days = (today - created).days
    status = "EXPIRED" if age_days > EXPIRY_DAYS else "VALID"
    results.append({
        "key": value,
        "created_date": created_str,
        "age_days": age_days,
        "status": status
    })
    print(value, "-", status, f"({age_days} days old)")

with open("output.json", "w") as file:
    json.dump(results, file, indent=2)

print("Result saved to output.json")