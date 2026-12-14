```mermaid
classDiagram
    class BankAccount {
        ~int accNo
        ~int id
        ~float balance
        ~String name
        ~List~String~ history
        +BankAccount(int accNo, String name, int id)
        +getBalance() float
        +deposit(float amount) void
        +withdraw(float amount) void
        +displayHistory() void
        +displayAccInfo() void
    }

    class Savings {
        ~float rate = 0.05
        +Savings(int accNo, String name, int id)
        +withdraw(float amount) void
        +calculateInterest(float years) void
    }

    class Fixed {
        ~float rate = 0.1
        +Fixed(int accNo, String name, int id)
        +withdraw(float amount) void
        +calculateInterest(float years) void
    }

    class Current {
        +Current(int accNo, String name, int id)
        +calculateInterest(float years) void
    }

    class Simulation {
        +main() void
    }

    BankAccount <|-- Savings
    BankAccount <|-- Fixed
    BankAccount <|-- Current

    Simulation ..> Savings : uses
    Simulation ..> Fixed : uses
    Simulation ..> Current : uses
```