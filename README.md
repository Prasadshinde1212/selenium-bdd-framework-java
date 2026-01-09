# Selenium BDD Automation Framework – Java

This repository contains a **Selenium BDD Automation Framework** developed using **Java, Cucumber, TestNG, and Maven**.  
The framework is designed based on **real-time automation project structure** and supports multiple features like Login, Register, Search Product, and Add To Cart.

---

## 🔧 Tech Stack
- Java
- Selenium WebDriver
- Cucumber (BDD)
- TestNG
- Maven
- Git & GitHub

---

## 📂 Project Structure
BDDCucumberFramework
│
├── src/main/java
│ └── (Application / utility classes)
│
├── src/test/java
│ ├── MyTestRunner
│ │ ├── TestRunner.java
│ │ ├── RegisterTestRunner.java
│ │ ├── SearchProductTestRunner.java
│ │ └── AddToCartProductTest.java
│ │
│ ├── RegisterDefinitions
│ │ ├── RegisterSteps.java
│ │ ├── SearchProduct.java
│ │ └── AddToCartProduct.java
│ │
│ └── StepDefinitions
│
├── src/test/resources
│ └── Features
│ ├── Login
│ ├── Register
│ │ ├── Register.feature
│ │ ├── SearchProduct.feature
│ │ └── AddToCartProduct.feature
│
├── driver
├── report_json
├── pom.xml
└── target


---

## ✨ Key Features
- BDD implementation using **Cucumber**
- Separate **Feature files and Step Definitions**
- Multiple **Test Runners** for modular execution
- Maven-based execution
- Easy to extend and maintain
- Suitable for **E-commerce automation scenarios**

---

## 🧪 Implemented Scenarios
- User Registration
- Login functionality
- Search Product
- Add Product to Cart

---

## 🧾 Sample Feature File

```gherkin
Feature: Search Product

  Scenario: User searches for a product
    Given user is on home page
    When user searches for a product
    Then relevant products should be displayed
--------------------------------------------------------
How to Run Tests
Run using Maven
mvn clean test

Run from Eclipse

Right-click on any *TestRunner.java

Select Run As → TestNG Test

📊 Reports

JSON reports generated in report_json folder

Maven reports available in target directory

💼 Real-Time Use Case

This framework represents real-world automation testing used in:

E-commerce applications

Functional testing

Regression testing

Smoke testing

👤 Author

Prasad Shinde
Software Test Engineer
GitHub: https://github.com/Prasadshinde1212
