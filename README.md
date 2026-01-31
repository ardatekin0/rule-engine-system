# RuleEngineSystem

A lightweight, event-driven rule engine implemented in Java. Processes events and executes actions based on user-defined rules and conditions.


## Features
- Define rules with specific conditions
- Trigger multiple actions for an event
- Supports actions like sending notifications and locking users
- JDBC & MySQL integration for rule and action storage



## Expected behavior:
- The user account is locked after exceeding failed login attempts.
- A notification is sent to the user.



## Project Structure

```
RuleEngineSystem/
│
├─ src/                  <- Java source files
│   ├─ Main.java
│   ├─ domain/
│   ├─ dto/
│   ├─ engine/
│   ├─ factory/
│   ├─ infrastructure/
│   └─ repository/
│   
├─ data/                 <- Database initialization script
│   └─ init.sql
│
└─ README.md
```

## Technologies
- Java
- MySQL
- JDBC
- Design Patterns (Factory, Singleton)
