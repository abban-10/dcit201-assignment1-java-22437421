# Mobile Money Wallet (Encapsulation)

## Files
- `MoMoWallet.java`: the wallet class
- `WalletTest.java`: demonstrates the required cases

## How to run
    javac MoMoWallet.java WalletTest.java
    java WalletTest

## Why there is no setBalance()
The balance should only change for a reason the wallet understands: a deposit,
a withdrawal or a transfer. Each of these goes through a method that checks the
rules and counts the transaction. A `setBalance()` would let any code replace the
balance with any value, skipping the PIN, the amount checks, the daily limit and
the transaction count.

## Why there is no getPin()
The PIN is a secret used to prove that the user may take money out. The class
never needs to hand it out, because `withdraw()`, `transfer()` and `changePin()`
receive a PIN and compare it inside the class. With a `getPin()`, any code holding
a wallet object could read the PIN and use it to withdraw or transfer money.

## What could go wrong if balance were public
Any code could write lines such as:

    wallet.balance = 1000000;              // money created from nothing
    wallet.balance = -500;                 // impossible negative balance
    wallet.balance = wallet.balance - 900; // no PIN, no daily limit

The transaction count would not change, so the records would no longer explain
the balance. A bug anywhere in the program could also corrupt it, and we would
have to search all the code, not just `MoMoWallet`, to find the cause.

## Assumptions and limits
- The task does not say when `withdrawnToday` resets, so it lasts as long as the
  wallet object. A real system would reset it each day.
- Money is stored as `double` to match the required method signatures. A real
  system would use `BigDecimal` or whole pesewas to avoid rounding errors.
- The PIN is stored as plain text and wrong attempts are not limited. A real
  system would hash the PIN and lock the wallet after repeated failures.

# Transport Fares (Inheritance)

## How to run
    javac *.java
    java VehicleTest

## Class hierarchy
    Vehicle
    ├── Trotro
    ├── Taxi
    └── IntercityBus
        └── VipBus

## Overriding getRegistrationNumber() in Taxi
I added this method to `Taxi` and compiled:

    @Override
    public String getRegistrationNumber() {
        return "TAXI";
    }

Compiler error:

    Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
        public String getRegistrationNumber() {
                      ^
      overridden method is final
    1 error

**Explanation:** `getRegistrationNumber()` is declared `final` in `Vehicle`, so
no subclass may replace it. This guarantees that every vehicle, whatever its
type, reports the registration number it was created with. Without `final`, a
subclass could return a different value and mislead code that relies on it. I
removed the method afterwards so that the program compiles.


# Staff Payroll (Polymorphism)

## How to run (Java 16 or later)
    javac *.java
    java PayrollTest

## Compile-time polymorphism (method overloading)
`Payroll` has two methods named `calculateBonus`:

- `calculateBonus(Employee e)`
- `calculateBonus(Employee e, double percent)`

The compiler chooses between them from the number of arguments in each call,
before the program runs.

## Run-time polymorphism (method overriding)
- `HourlyEmployee` and `CommissionEmployee` override `calculatePay()`.
- `HourlyEmployee`, `CommissionEmployee` and `Intern` override `getRole()`.
- `toString()` calls `getRole()` and `calculatePay()`, and `totalPayroll()` and
  `calculateBonus()` call `calculatePay()`. Which version runs depends on the
  object, and is decided while the program runs.

## Why each employee prints the correct role
The array type `Employee[]` only says what kind of reference each element is. It
decides which methods we are allowed to call. Each element still refers to an
object of its own class, such as an `Intern`. When `getRole()` is called, Java
looks at the actual object and runs that class's version (dynamic method
dispatch). Inside `toString()`, `getRole()` means `this.getRole()`, so the same
rule applies even though `toString()` is written only once, in `Employee`.

## Note on instanceof
`describe()` uses `instanceof` with pattern matching, as the task requires. It
tests the object's class at run time and gives a variable of that type, so no
separate cast is needed.


# Student Notification Service (Abstraction)

## How to run (Java 16 or later)
    javac *.java
    java NotificationTest

## Trying to create a Notification
I added this line to `main` and compiled:

    Notification n = new Notification("0241234567", "Hello");

Compiler error:

    Main.java:3: error: Notification is abstract; cannot be instantiated
            Notification n = new Notification("0241234567", "Hello");
                             ^
    1 error

**Explanation:** `Notification` is declared `abstract`. It has no code for
`getChannel()`, `isValidRecipient()` or `getCost()`, so an object of exactly this
class would not know how to carry out `send()`. We must create a concrete
subclass such as `SmsNotification`. A variable of type `Notification` can still
refer to it. I removed the line afterwards so that the program compiles.

## Why Notification is an abstract class
All notifications *are* the same kind of thing and share state and behaviour:
a recipient, a message and the `send()` method. An abstract class can hold the
private fields, the constructor and the `final` `send()` method, while leaving
the channel-specific parts to subclasses. An interface cannot have instance
fields, constructors or `final` methods.

## Why Schedulable is an interface
Scheduling is an extra ability that only some notifications have: SMS and email,
but not push. It carries no shared data. A class can extend only one class but
can implement many interfaces, so SMS and email can add this ability while still
extending `Notification`. `scheduleAll()` asks only whether a notification is
`Schedulable`, so a new schedulable channel needs no change to
`NotificationService`.