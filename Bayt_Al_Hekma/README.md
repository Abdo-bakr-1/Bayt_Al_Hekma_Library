# Bayt Al Hekma Library Management System

A simple Java console app for managing library items, members, borrowing, returning, and late fees in memory using arrays.

## What it does

- Add books, magazines, and DVDs (up to 10 items)
- Register students (limit 3) and teachers (limit 5) (up to 10 members)
- Display all items and members
- Borrow and return items with borrowing limit checks
- Calculate late fees on return (Book 0.50, Magazine 0.25, DVD 1.00 EGP per day)

## Files

- `LibraryItem.java`, `Book.java`, `Magazine.java`, `DVD.java`
- `Member.java`, `Student.java`, `Teacher.java`
- `Library.java`
- `Main.java`
- `TESTS.md`

## How to run

Make sure Java 17 or newer is installed, then run:

```bash
javac *.java
java Main
```
