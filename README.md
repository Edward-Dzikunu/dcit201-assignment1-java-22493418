# DCIT 201 – Object-Oriented Programming Assignment 1

## Student Information

- **Full Name:** Dzikunu Edward
- **Student ID:** 22493418
- **Course:** DCIT 201 – Object-Oriented Programming
- **Repository:** https://github.com/Edward-Dzikunu/dcit201-assignment1-java-22493418

---

## Question 1: Encapsulation – Mobile Money Wallet

### Implementation

The `MoMoWallet` class represents a mobile money wallet. It uses private fields to protect important information such as the owner's name, phone number, PIN, balance, daily withdrawals and transaction count.

The class provides methods for depositing money, withdrawing money, transferring money and changing a PIN. It also validates phone numbers and PINs.

### How to Run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Testing

The program was tested with successful and unsuccessful operations, including valid and invalid deposits, incorrect PINs, withdrawals, transfers, daily withdrawal limits, PIN changes and invalid phone numbers.

### Reflection

**1. Why should there be no setBalance() or getPin() method?**

A `setBalance()` method could allow someone to change the wallet balance without making a proper deposit or withdrawal. A `getPin()` method could expose the owner's confidential PIN. Keeping these details private helps protect the wallet and maintain data integrity.

**2. What could go wrong if balance were public?**

Anyone with access to the object could directly change its balance. This could allow unauthorized transactions and make it difficult to maintain accurate financial records.

---

## Question 2: Inheritance – Vehicle Management System

### Implementation

The program uses a parent class called `Vehicle` and four subclasses: `Trotro`, `Taxi`, `IntercityBus` and `VipBus`.

Each subclass inherits common vehicle properties and methods from its parent class. Some subclasses override the `calculateFare()` and `getDetails()` methods to provide their own behaviour.

The `VehicleTest` class stores different vehicle objects in a single `Vehicle[]` array and calculates their fares for a 20-kilometre journey.

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### How to Run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Testing

The program was tested using all five vehicle types. The test confirmed that each vehicle displays its details and calculates its fare according to its own fare rules.

### Reflection

**1. What happens if you try to override getRegistrationNumber() in Taxi?**

The Java compiler produces an error because the `getRegistrationNumber()` method in the parent `Vehicle` class is declared `final`. Therefore, subclasses such as `Taxi` cannot override it.

**Actual compiler error:**

```text
Taxi.java:38: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
1 error
```

**2. Why is final useful for getRegistrationNumber()?**

Using `final` prevents subclasses from changing the method's implementation. This ensures that all vehicle subclasses use the same method to retrieve their registration numbers.


---

## Question 3: Polymorphism

_To be completed._

## Question 4: Abstraction

_To be completed._

---

## AI Tool Usage Declaration

I used ChatGPT as a learning and debugging assistant to understand the assignment requirements, review my implementation and troubleshoot programming errors. I reviewed and tested the code as part of my learning process.