# Final Project
Student Budget Tracker

This project is a student budget tracker that allows users to manage income and expenses. Transactions are applied to an accound balance which demonstrates object oriented programming principals. 

``` mermaid

classDiagram

class Transaction {
  - Double amount
  - String description
  - String category
  + Apply (double balance)
}

class Income {
  + Apply (double balance)
}

class Expense {
  + Apply (double balance)
}

class Account {
  - Double balance
  - ArrayList - transaction
  + Add transaction (transaction t)
  + GetBalance () double
  + Print transactions ()
}

class BudgetTracker {
  - Account 
  + AddIncome (double amt, string desc, string cat)
  + AddExpense (double amt, string desc, string cat)
  + ShowBalance ()
}

class Main {
  + Main (string[] args)
}




Transaction <|-- Income
Transaction <|-- Expense
Account *-- Transaction
BudgetTracker --> Account
Main --> BudgetTracker
```
