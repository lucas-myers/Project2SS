Name: Lucas Myers
Partner: Jon Campbell
Project: CS3780 Project 2 - Passwords and Authentication
Environment: IntelliJ IDEA, Java

How to Compile:
Open the project in IntelliJ and run Main.java.

How to Run:
Run Main.java and choose from the menu:
1. Create Account
2. Authenticate
3. Crack Password File
4. Exit

Password File Formats:
Type 1:
username:plaintextPassword

Type 2:
username:hashedPassword

Type 3:
username:salt:hashedPasswordPlusSalt

Notes:
- Usernames must be exactly 10 alphabetic characters.
- Passwords must contain only digits.
- The salt is one byte represented as a two character hexadecimal string.
- SHA-256 is used for hashing.