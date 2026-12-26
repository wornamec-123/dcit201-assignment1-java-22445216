# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

- **Name:** WORNAME CELESTINE AMI
- **Student ID:** 22445216
- **Repository:** https://github.com/wornamec-123/dcit201-assignment1-java-22445216

## How to Run Each Question
- **Q1 (Encapsulation):** `cd q1-encapsulation && javac *.java && java WalletTest`
- **Q2 (Inheritance):** `cd q2-inheritance && javac *.java && java VehicleTest`
- **Q3 (Polymorphism):** `cd q3-polymorphism && javac *.java && java PayrollTest`
- **Q4 (Abstraction):** `cd q4-abstraction && javac *.java && java NotificationTest`

## Outputs

### Q1 Output
WalletTest
Deposit: true
Invalid deposit: false
Wrong PIN: false
Withdraw: true
Transfer: true
Too much: false
Daily limit: false
Change PIN: true
Invalid phone number
Ama (024****567): GHS 5300.00
Kojo (055****567): GHS 200.00

### Q2 Output

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 15.0 km: GHS 26.00

Reg: GW-5678-24 | Capacity: 4 | A/C: true
Fare for 15.0 km: GHS 51.00

Reg: AS-9012-24 | Capacity: 45 | Destination: Kumasi
Fare for 15.0 km: GHS 65.25

Reg: GT-3456-24 | Capacity: 35 | Destination: Tamale | Wi-Fi: true
Fare for 15.0 km: GHS 95.74

### Q3 output
=== Staff Payroll ===
[ST-001] Ama Mensah (Salaried) - GHS 4500.00
[ST-002] Kwame Boateng (Hourly) - GHS 6387.50
[ST-003] Esi Adjei (Commission) - GHS 3200.00
[ST-004] Kofi Owusu (Intern) - GHS 1200.00

Total Payroll: GHS 15287.50

=== Bonus Calculations (for Esi Adjei) ===
Default (10%): GHS 320.00
Custom (15%): GHS 480.00

=== Descriptions ===
Ama Mensah is on a fixed amount.
Kwame Boateng worked 175.0 hours.
Esi Adjei sold GHS 15000.00.
Kofi Owusu is on a fixed amount.


### Q4 output
=== Sending All Notifications ===
[SMS] Sent to 0241234567: "Lectures start at 8:00 AM tomo..." (Cost: GHS 0.05)
[SMS] Sent to 0509876543: "Reminder: Your DCIT 201 Assign..." (Cost: GHS 0.10)
[Email] Sent to student@ug.edu.gh: "Your lab results have been pos..." (Cost: GHS 0.00)
[Push] Sent to tok_abc12345678: "New announcement in DCIT 201." (Cost: GHS 0.00)
[SMS] FAILED: Invalid recipient (12345)
[Email] FAILED: Invalid recipient (bad-email.com)
[Push] FAILED: Invalid recipient (tok_short)

Total Cost (valid notifications): GHS 0.15

=== Scheduling All Valid Schedulable Notifications ===
[SMS] Scheduled for 2026-12-27 09:00 to 0241234567
[SMS] Scheduled for 2026-12-27 09:00 to 0509876543
[Email] Scheduled for 2026-12-27 09:00 to student@ug.edu.gh

## Written Answers

### Q1: Why no `setBalance()` / `getPin()`? /What could go wrong if balance were public

Why no `setBalance()`:Allowing a direct setter would let outside code bypass validation rules (negative/zero deposits, overdrafts, daily limits, and transaction counting).

Why no getPin()? Exposing the PIN getter leaks sensitive authentication data to callers outside the class.

What could go wrong if balance were public: Any caller could set balance to a negative value, drain funds without authorization, skip withdraw()/transfer() checks, or mutate balances without updating transactionCount or enforcing DAILY_LIMIT.

### Q2: Class Hierarchy & Overriding `getRegistrationNumber()`

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
└── VipBus
 
**error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final**

Vehicle marks getRegistrationNumber() as final, so subclasses are not allowed to override it.

### Q3: Compile-Time vs Run-Time Polymorphism
Compile-time polymorphism (overloading): Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent) are resolved at compile time based on the argument types.

Run-time polymorphism (overriding / dynamic dispatch): Calling e.calculatePay(), e.getRole(), and e.toString() on elements of Employee[] dispatches to the actual subclass implementation at runtime, and Payroll.describe(Employee e) inspects the runtime object using instanceof pattern matching.

Why each employee prints the correct role from Employee[]: Although the array reference type is Employee, Java resolves overridden instance methods using the object's runtime class, and Employee.toString() calls getRole() and calculatePay() dynamically rather than reading raw fields directly.


### Q4: `new Notification(...)` Error & Abstract Class vs Interface

Compiler error for new Notification(...) in main:

Plaintext
error: Notification is abstract; cannot be instantiated
Explanation: An abstract class can declare unimplemented abstract methods (getChannel(), isValidRecipient(), getCost()), so Java blocks direct instantiation until concrete subclasses implement them.

Why Notification is an abstract class while Schedulable is an interface: Notification models an is-a hierarchy with shared state (recipient, message) and a final template method (send()), whereas Schedulable models an optional can-do capability implemented only by channels that support scheduling (SmsNotification, EmailNotification).

## AI Tool Statement
Used an AI assistant to clarify OOP concepts, review Java compiler errors, and help structure documentation; all submitted code and repository commits were reviewed and tested locally.