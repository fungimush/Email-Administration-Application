# Email Administration Application

A Java console application that creates company email accounts for new employees. An IT administrator enters a new employee's name and department, and the app generates their email address, a random password and default mailbox settings.

## Features

- Generates a company email address in the format `firstname.lastname@department.company.com`
- Department selection: Sales, Development, Accounting or none
- Generates a random 10-character password from letters, numbers and symbols
- Sets a default mailbox capacity of 500 MB, which can be changed
- Lets the user set an alternate email address and change the password
- Displays a summary of the new account: display name, company email and mailbox capacity

## Tech stack

- Java (core Java, no external libraries)
- Object-oriented design: encapsulation with private fields, a constructor, getters and setters
- `Scanner` for console input

## Project structure

```
src/emailapp
├── Email.java      Email account model: address, password and mailbox logic
└── EmailApp.java   Entry point: reads the employee's name and prints the account details
```

## How to run

You need a Java JDK installed.

```bash
# Compile
javac -d out src/emailapp/*.java

# Run
java -cp out emailapp.EmailApp
```

You can also open the project in IntelliJ IDEA and run `EmailApp`.

## Example

```
Enter your firstname: Jane
Enter your lastname: Moyo
New Employee: Jane Moyo
DEPARTMENT CODES:
1 for Sales
2 for Development
3 for Accounting
0 for none
Enter the department code: 2
Your password is 7QK!X2M@PA
DISPLAY NAME: Jane Moyo
COMPANY EMAIL: jane.moyo@dev.escrowlite.com
MAILBOX CAPACITY: 500MB
```

The password is randomly generated, so yours will be different.

## Possible improvements

- Use `SecureRandom` instead of `Math.random()` for password generation
- Add input validation for names and department codes
- Add JUnit tests for email and password generation
