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

### Sample Output

===== MOBILE MONEY WALLET TEST =====
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Additional deposit: true
Insufficient balance: false
Daily limit exceeded: false
PIN change: true
New PIN verification: true
Transfer to same wallet: false
Transfer to null wallet: false
Incorrect old PIN: false
Invalid new PIN: false
Invalid phone caught: Invalid phone number.

===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 6300.00
Kwame Asante (055****543): GHS 500.00

Ama transactions: 5
Kwame transactions: 1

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


### Sample Output

===== VEHICLE FARE REPORT =====

Reg: GR-1234-24 | Capacity: 15
Fare for 20.0 km: GHS 50.00

Reg: GT-4567-25 | Capacity: 18 | Route: Madina - Legon
Fare for 20.0 km: GHS 31.00

Reg: GW-7890-24 | Capacity: 4 | Air Conditioned: true
Fare for 20.0 km: GHS 66.00

Reg: GS-2345-25 | Capacity: 50 | Company: VIP Jeoun
Fare for 20.0 km: GHS 70.00

Reg: GR-6789-25 | Capacity: 45 | Company: STC | Wi-Fi Available: true
Fare for 20.0 km: GHS 135.00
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



## Question 3: Polymorphism – Employee Payroll System

### Implementation

The payroll system uses an `Employee` parent class and three subclasses: `HourlyEmployee`, `CommissionEmployee` and `Intern`.

Each subclass provides its own role and, where necessary, its own pay calculation. The `Payroll` class calculates total payroll, employee bonuses and employee descriptions.

### How to Run

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Testing

The program was tested with salaried, hourly, commission-based and intern employees. It successfully calculated individual salaries, overtime, commission, total payroll and both default and custom bonuses.


### Sample Output

===== EMPLOYEE PAYROLL REPORT =====
Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3000.00
Staff ID: EMP002 | Name: Kwame Asante | Role: Hourly | Pay: GHS 3500.00
Staff ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 2500.00
Staff ID: EMP004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00

===== TOTAL PAYROLL =====
Total Payroll: GHS 10200.00

===== BONUS CALCULATIONS =====
Default Bonus (10%): GHS 300.00
Custom Bonus (15%): GHS 450.00

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah receives fixed monthly pay of GHS 3000.00.
Kwame Asante worked 170.0 hours.
Akosua Boateng made sales worth GHS 10000.00.
Yaw Owusu receives fixed monthly pay of GHS 1200.00.
### Reflection

**1. What is the difference between compile-time and runtime polymorphism?**

Compile-time polymorphism occurs when Java determines which overloaded method to use during compilation. Runtime polymorphism occurs when Java determines which overridden method to execute while the program is running.

**2. Why does each employee display the correct role even though they are stored in an Employee[] array?**

Each object inherits from the `Employee` class and overrides the `getRole()` method where necessary. Java uses the actual object type at runtime to select the correct implementation.


## Question 4: Abstraction – Notification System

### Implementation

The notification system demonstrates abstraction through an abstract parent class called `Notification` and an interface called `Schedulable`.

The `Notification` class contains private final recipient and message fields. It also defines abstract methods for retrieving the notification channel, validating recipients and calculating notification costs.

Three concrete classes extend `Notification`:

- `SmsNotification`: validates phone numbers and charges GHS 0.05 per 160 characters or part thereof.
- `EmailNotification`: validates email addresses and provides free notifications.
- `PushNotification`: validates device tokens and provides free notifications.

The `Schedulable` interface defines the `schedule()` method. SMS and Email implement this interface, while Push notifications do not.

The `NotificationService` class uses an `ArrayList` to store notifications, send them and calculate the total cost of valid notifications. It also schedules valid notifications that implement `Schedulable`.

### How to Run

Open the terminal and run:

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Testing

The program was tested with valid and invalid SMS numbers, email addresses and push notification tokens.

It also tested SMS messages exceeding 160 characters, notification costs, total costs and scheduling.

The successful test results included:

- First SMS cost: GHS 0.05.
- Second SMS cost: GHS 0.10.
- Email cost: GHS 0.00.
- Push notification cost: GHS 0.00.
- Total cost of valid notifications: GHS 0.15.

Invalid recipients were rejected. Only valid SMS and Email notifications were scheduled.

### Sample Output

===== NOTIFICATION REPORT =====
Channel: SMS | Recipient: 0241234567 | Message: Your mobile money transaction ... | Cost: GHS 0.05
Channel: SMS | Recipient: 0551234567 | Message: Your account has been credited... | Cost: GHS 0.10
FAILED: Invalid recipient for SMS
Channel: Email | Recipient: student@example.com | Message: Your university registration w... | Cost: GHS 0.00
FAILED: Invalid recipient for Email
Channel: Push Notification | Recipient: tok_123456789 | Message: You have received a new notifi... | Cost: GHS 0.00
FAILED: Invalid recipient for Push Notification

Total Cost of Valid Notifications: GHS 0.15

===== SCHEDULED NOTIFICATIONS =====
SMS scheduled for 2026-12-26 10:00 AM to 0241234567
SMS scheduled for 2026-12-26 10:00 AM to 0551234567
Email scheduled for 2026-12-26 10:00 AM to student@example.com

### Abstraction Experiment

I attempted to create an object directly from the abstract `Notification` class.

The compiler returned this error:

```text
Notification is abstract; cannot be instantiated
```

This confirms that an abstract class cannot be instantiated directly. It must be extended by a concrete subclass.

### Reflection: Abstract Class vs Interface

An abstract class is useful when related classes need to share common properties, constructors and behaviours. In this project, all notification types share a recipient, message and sending process.

An interface is useful when different classes need to implement a common capability. The `Schedulable` interface allows SMS and Email notifications to support scheduling without forcing Push notifications to implement a method they do not need.

## AI Tool Usage Declaration

I used ChatGPT as a learning and debugging assistant to understand the assignment requirements, review my implementation and troubleshoot programming errors. I reviewed and tested the code as part of my learning process.