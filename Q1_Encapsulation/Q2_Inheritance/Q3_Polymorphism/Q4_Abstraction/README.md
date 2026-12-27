# DCIT 201 – Java Assignment 1

## Student Information

- **Full Name:** Antwi Baffour Stein Plange
- **Student ID:** 22463572
- **GitHub Repository:** https://github.com/plangestein-art/dcit201-assignment1-java-22463572.git

## Project Structure

```text
dcit201-assignment1-java/

dcit201-assignment1-java-YourStudentID/
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
├── q4-abstraction/
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
│
├── README.md
└── .gitignore``

## How to Compile and Run

Open the terminal in the folder of the question you want to run.

Compile the Java files:

```bash
javac *.java
```

Run the relevant test class:

- Question 1: `java WalletTest`
- Question 2: `java VehicleTest`
- Question 3: `java PayrollTest`
- Question 4: `java NotificationTest`

Each question can be compiled and run independently.

---

## Question 3: Polymorphism – Staff Payroll

### Compile-time polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

There are two methods with the same name:

- `calculateBonus(Employee e)` calculates a 10% bonus.
- `calculateBonus(Employee e, double percent)` calculates a bonus using a percentage supplied by the user.

Java determines which method to call based on the arguments provided.

### Runtime polymorphism

Runtime polymorphism is demonstrated through method overriding.

The classes `HourlyEmployee`, `CommissionEmployee` and `Intern` override methods inherited from `Employee`.

The program stores different employee objects in one `Employee[]` array. When the program calls `toString()`, the correct overridden `getRole()` and `calculatePay()` methods are used for each object.

This happens because Java determines the actual object type at runtime, even though the reference type is `Employee`.

### Test Output

Paste your actual output from running:

```bash
java PayrollTest
```

---

## Question 4: Abstraction – Student Notification Service

### Why Notification is an abstract class

`Notification` is an abstract class because it provides common fields, a constructor, getters and a common `send()` method for all notification types.

It also declares abstract methods that the subclasses must implement.

It cannot be instantiated directly because it represents a general notification rather than a specific notification channel.

### Why Schedulable is an interface

`Schedulable` is an interface because it defines a scheduling behaviour that different notification classes can implement.

SMS and email notifications implement this interface, while push notifications do not.

This allows the program to schedule only notification types that support scheduling.

### Trying to instantiate Notification

I tried creating a Notification object directly:

```java
Notification notification =
    new Notification("0241234567", "Hello");
```

The compiler produces an error because `Notification` is an abstract class and cannot be instantiated directly.

To create notifications, I must use its concrete subclasses, such as `SmsNotification`, `EmailNotification` or `PushNotification`.

### Test Output

Paste your actual output from running:

```bash
java NotificationTest
```

---

## AI Usage Statement

I used AI assistance to help explain Java concepts, understand errors and review my implementation. I checked and tested the code using VS Code.
