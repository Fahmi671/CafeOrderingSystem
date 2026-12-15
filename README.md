# Cafe Ordering System

A desktop **cafe ordering system** written in Java. Customers choose dine-in or takeaway, pick items from a digital menu and pay, while cafe staff manage the menu and prices.

> Group project for **BCS2143 Object Oriented Programming**, Semester I 2024/2025, Faculty of Computing, Universiti Malaysia Pahang Al-Sultan Abdullah (UMPSA).

## The problem

Cafes that rely on manual ordering suffer from long queues, miscommunication, order errors and extra workload for staff.

## The solution

A digital ordering system where customers order on their own and staff can focus on preparing food, with easy menu management for the cafe.

## Features

**Customer**
- Choose dine-in or takeaway
- View the digital menu and select items
- Place an order and make payment

**Staff**
- View the menu
- Add, edit and remove menu items and prices, stored in a database

## Object-oriented concepts used

| Concept | Where it is applied |
|---|---|
| Encapsulation | Private attributes with getters and setters in all model classes |
| Inheritance | `Food` and `Drink` extend the abstract `Menu` class |
| Abstraction | Abstract `Menu` class shared by all menu items |
| Polymorphism | Menu items handled through the `Menu` type |
| Composition and aggregation | `Order`, `Payment`, `Customer` and `Staff` work together to complete an order |
| Database access | Insert, edit, delete and search on menu items using JDBC and MySQL |
| GUI | Java Swing screens for customers and staff |

## Tech stack

- **Language:** Java
- **GUI:** Java Swing
- **Database:** MySQL, accessed with JDBC
- **IDE:** NetBeans (Ant project)

## Project structure

```
src/CafeOrderingSystem/
├── Menu, Food, Drink            Menu item classes
├── Customer, Staff              User classes
├── Order, Payment               Ordering and payment
├── CafeMain                     Entry point
└── *GUI                         Swing screens (customer and staff)
```

## Team

- Muhammad Amir Firdaus bin Mohd Rodhi
- Mohamad Fahmi bin Mohd Razali
- Muhammad Aliff Haiqal bin Abdul Hajid
- Muhammad Adeeb 'Irfaan bin Abdul Hanim
