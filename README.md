# 🧪 UI Test Automation - RealWorld App

This project contains UI test automation for the RealWorld Angular application using Selenium, Java, and JUnit 5.

---

## 🚀 Tech Stack

- Java 17
- Selenium 4
- JUnit 5
- Maven
- Page Object Model (POM)

---

## 📁 Project Structure

framework/
- base → Base classes (driver, reusable methods)
- pages → Page Object classes

tests/
- Test classes

---

## ✅ Covered Test Scenarios

- User Registration & Login
- Create Article
- Edit Article
- Delete Article
- Follow User
- Tag Filter 

---

## ⚙️ Setup Instructions

### 1. Clone repository

git clone https://github.com/YOUR_USERNAME/YOUR_REPO.git  
cd YOUR_REPO

---

### 2. Install dependencies

mvn clean install

---

### 3. Run the application

Make sure the app is running at:

http://localhost:4200

---

### 4. Run tests

mvn test

or run directly from IntelliJ

---

## 🧠 Design Decisions

- Page Object Model used for maintainability
- Locators defined as private to ensure encapsulation
- Explicit waits used for stability
- Reusable methods implemented in BasePage

---

## ⚠️ Notes

- Tests assume the application is running locally
- Chrome browser is used by default
- Dynamic data (timestamps) used to avoid conflicts

---

## 👤 Author

Zeynep Soylu