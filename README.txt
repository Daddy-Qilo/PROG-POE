# Login Project (Part 1 - PROG5121 POE)

This project implements the **registration and login feature** required for Part 1 of the POE.

## Features
- Username validation (underscore + max 5 chars)
- Password complexity validation (>=8 chars, capital, number, special char)
- Cell phone number validation (South African format: +27xxxxxxxxx)
- Registration with proper error messages
- Login with proper authentication
- Unit tests included

## How to Run
1. Open this project in NetBeans (or any Java IDE).
2. Compile and run `Login.java`.
3. Run `LoginTest.java` to execute the JUnit 5 unit tests.

## Note on Regex Attribution
The regex used in `checkCellPhoneNumber()` was generated with assistance from ChatGPT.

Reference (APA style):
OpenAI. (2025). *ChatGPT* (GPT-5). Retrieved from https://chat.openai.com/
