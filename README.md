# Bayt Al Hekma Library Management System

A Java console application for a small community library. Staff can add books,
magazines, and DVDs, register students and teachers, lend and return items, and
calculate late fees. Everything is stored in memory using arrays.

FYI: both README.md and TESTS.md are AI generated. But the tests was tried by me and it matches the submitted results in TESTS.md

## Menu

| Option | Action |
|--------|--------|
| 1 | Add item (Book, Magazine, or DVD) |
| 2 | Register member (Student or Teacher) |
| 3 | Display all items |
| 4 | Display all members |
| 5 | Borrow item |
| 6 | Return item and show the late fee |
| 0 | Exit |

## Project Structure

```
src/
├── Main.java                  Console menu and input validation
├── Library.java               Item and member arrays, borrowing and returning rules
├── LibraryItems/
│   ├── LibraryItem.java       Abstract parent: ID, title, borrower ID, late fee
│   ├── BookLibraryItem.java   Author, EGP 0.50 per day
│   ├── MagazineLibraryItem.java  Issue number, EGP 0.25 per day
│   └── DVDLibraryItem.java    Duration in minutes, EGP 1.00 per day
└── Members/
    ├── Member.java            Abstract parent: ID, name, held count
    ├── StudentMember.java     Grade 1-12, up to 3 items
    └── TeacherMember.java     Department, up to 5 items
```

## Design

- **`LibraryItem` and `Member`** are abstract parents. Each child class supplies
  its type name, its extra detail, and its late fee or borrowing limit.
  `getSummary()` uses polymorphism to build one line for any item or member.
- **`Library`** enforces every rule that involves both an item and a member:
  unique IDs, array capacity, availability, borrowing limits, and making sure
  only the member holding an item can return it. If a check fails, it prints the
  reason and changes nothing.
- **`Main`** validates the raw input before creating any object: numbers,
  positive values, non-blank text, and grade range. If an entry is invalid, it
  explains why and asks for that field again, so typing letters into a number
  field never crashes the program.
- An item stores its borrower by membership ID, and `0` means available. A
  member's held count always matches the number of items showing that member's
  ID as the borrower.

## Tests

See [TESTS.md](TESTS.md).