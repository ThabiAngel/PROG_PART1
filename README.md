# PROG_PART1
# Chat App – Registration & Login System (Java)

This project implements a simple registration and login feature for a chat application, demonstrating Object-Oriented Programming (OOP) principles, input validation, and file handling for message storage. The system includes user registration, login, message management, and basic validation for fields like username, password, and cellphone number.

## 📌 Features

### Registration System:
- **Username Validation**: 
  - Must contain an underscore (_) and be 5 characters or less.
  
- **Password Complexity Rules**:
  - Minimum of 8 characters.
  - At least 1 uppercase letter.
  - At least 1 digit.
  - At least 1 special character (e.g., !@#$%^&*).
  
- **Cellphone Validation**:
  - Must include the international country code.
  - Supports South African format: `+27#########`.

### Login System:
- Verifies stored username and password.
- Provides success or failure messages.

### Messaging System:
- **Actions**: Users can send, discard, or store messages.
- **Message Validation**: Ensures message body does not exceed 250 characters.
- **Message Hash**: A unique hash is generated for each message based on its ID and content.
- **Storage**: Messages can be stored in a file for later retrieval.

### Unit Tests (JUnit 5):
- **Test Cases**:
  - Username validation.
  - Password complexity.
  - Cellphone validation.
  - Login success/failure.

### Message Flags (Future Work):
- Message Sent
- Message Received
- Message Read

---

## 📂 Project Structure

src/
├── main/java/za/co/monte/chat/
│ ├── Message.java # Message class with validation and action handling
│ ├── POEPart1.java # Main application entry point
│ ├── Registration.java # User registration logic
│ └── login.java # User login logic
└── test/java/za/co/monte/chat/
└── LoginTest.java # JUnit test class for login functionality


---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven or NetBeans IDE
- GitHub account

### Clone the Repository
```bash
git clone https://github.com/Monte-Ntuli/-Programming-1A-PROG5121-2025
cd chat-app-poe

Run the App

Using Maven:

mvn compile exec:java -Dexec.mainClass="za.co.monte.chat.POEPart1"

Using NetBeans:

Open the project in NetBeans.

Right-click POEPart1.java and click Run.

mvn test
📖 References

Quickblox – Beginner’s Guide to Chat App Architecture

APA Style – How to cite ChatGPT

👨‍💻 Author

Name: Thabiso Angel Mulaudzi 

Student Number: ST10477067

Module: PROG5121

✅ Rubric Coverage

✔ Username validation implemented

✔ Password validation implemented

✔ Regex cellphone validation (ChatGPT-assisted)

✔ Login authentication messages

✔ JUnit test cases (assertEquals, assertTrue, assertFalse)

✔ Code follows clean standards (no redundancy, clear methods)
