# Banking Simulator (Core Java)

Console-based banking/wallet simulator built with Core Java.

## Features
- OOP hierarchy (`Account`, `SavingsAccount`) with custom `InsufficientBalanceException`
- `BigDecimal` for currency and balance rules (minimum balance: 500.00)
- `LinkedHashMap` for in-memory account lookup
- `Base64`-encoded transaction history persisted to `accounts.csv`

## Run
javac *.java
java Main
