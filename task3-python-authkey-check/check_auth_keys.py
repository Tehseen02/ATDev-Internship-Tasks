import json
from datetime import date, datetime

EXPIRY_DAYS = 25

with open("input.json", "r") as file:
    keys = json.load(file)

today = date.today()
results = []

for item in keys:
    created = datetime.strptime(item["created_date"], "%Y-%m-%d").date()
    age_days = (today - created).days
    is_expired = age_days >= EXPIRY_DAYS

    result = {
        "key": item["key"],
        "created_date": item["created_date"],
        "age_days": age_days,
        "status": "EXPIRED" if is_expired else "VALID"
    }
    results.append(result)
    print(result["key"], "-", result["status"], f"({age_days} days old)")

with open("output.json", "w") as file:
    json.dump(results, file, indent=2)

print("Result saved to output.json")