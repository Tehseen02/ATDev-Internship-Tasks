# Task 3 - Auth Key Expiry Check (Python)

Python script that reads auth keys from input.json and checks if a key is expired. A key expires after 25 days from its created date.

## How to Run

    py check_auth_keys.py

## Input
input.json contains keys with created_date in YYYY-MM-DD format.

## Output
Prints VALID or EXPIRED for each key and saves the result to output.json.