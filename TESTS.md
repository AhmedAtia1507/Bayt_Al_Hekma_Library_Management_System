# Tests

Setup used for all tests: 
- Student **Sara** (ID 101, grade 9)
- Teacher **Omar** (ID 102, Science). 
- Items: 
  - Book **201** "Clean Code" "Author: J.K. Rowling"
  - Magazine **202** "National Geographic" "Issue: 9"
  - DVD **203** "Inception" "Duration: 150.0"
  - Book **204** "Harry Potter" "Author: Tony Stark"
  - DVD **205** "Avengers Doomsday" "Duration: 180.0"
  - DVD **206** "Dune part 3" "Duration: 180.0"
  - DVD **207** "Captain America" "Duration: 140.0"
  - DVD **208** "Captain America: The Winter Soldier" "Duration: 140.0"
  - DVD **209** "Captain America: Civil War" "Duration: 140.0"
  - DVD **210** "Loki" "Duration: 140.0"

## Required Tests

| # | Test | Steps | Expected | Actual | Result |
|---|------|-------|----------|--------|--------|
| 1 | Successful borrow and late return | Sara borrows Book 201, then returns it 6 days late | Book shows borrower 101 and Sara shows 1/3; after the return the book is available, Sara shows 0/3, and the fee is EGP 3.00 | Book showed `Borrower ID: 101` and Sara `1 out of 3`; after the return it printed `Late Fees: 3.00 EGP`, the book showed `Available: true`, and Sara `0 out of 3` | Pass |
| 2 | On-time return | Sara borrows Book 201 and returns it with 0 late days | Fee EGP 0.00; book available; Sara 0/3 | Printed `Late Fees: 0.00 EGP`; book `Available: true`; Sara `0 out of 3` | Pass |
| 3 | Borrow an item someone already holds | While Sara holds 201, Omar tries to borrow 201 | Rejected; no record changes | `Sorry!! This item currently not available at the moment`; 201 still borrowed by 101; Omar still 0/5 | Pass |
| 4 | Return with the wrong member ID | While Sara holds 201, Omar tries to return 201 | Rejected; no fee; no record changes | `Member ID entered currently does not borrow this item ID`; no fee printed; 201 still borrowed by 101; Sara still 1/3 | Pass |
| 5 | Student borrows a 4th item | Sara borrows 201, 202, and 203, then tries 204 | 4th borrow rejected; Sara stays at 3/3 | `Sorry!! This member reached the limit for borrowing`; Sara `3 out of 3`; 204 stayed available | Pass |
| 6 | Teacher borrows a 6th item | Omar borrows 204-208 (5 items), then tries 209 | 6th borrow rejected; Omar stays at 5/5 | `Sorry!! This member reached the limit for borrowing`; Omar `5 out of 5`; 209 stayed available | Pass |
| 7 | Magazine returned late | Sara borrows Magazine 202 and returns it 4 days late | Fee EGP 1.00 | `Late Fees: 1.00 EGP` | Pass |
| 8 | DVD returned late | Omar borrows DVD 208 and returns it 10 days late | Fee EGP 10.00 | `Late Fees: 10.00 EGP` | Pass |
| 9 | Letters where a number is expected | Enter `abc` at the menu, and `x1` as a member ID | Error message; program keeps running | `Invalid number format entered!! Please enter an integer value`, then the same prompt again; the program continued | Pass |
| 10 | Duplicate ID and full array | Add another book with ID 201; then, with 10 items stored, add item 211 | Both rejected; nothing stored | `Sorry!! This item is already in our system`; with 10 items, `Sorry!! Library is full with items`; the item list still shows 10 items | Pass |

## Extra Tests

| # | Test | Steps | Expected | Actual | Result |
|---|------|-------|----------|--------|--------|
| 11 | Empty lists | Choose options 3 and 4 before adding anything | Helpful message | `There is no current items in our system yet!!` and `There is no current members in our system yet!!` | Pass |
| 12 | Blank title | Enter spaces as the title of a new book | Error; asked again | `Invalid String Entered!!! Must not be blank. Please try again`, then the title prompt again | Pass |
| 13 | Grade out of range | Enter grade 15 for a student | Error; asked again | `Invalid Student Grade Entered!! Please try again` | Pass |
| 14 | Negative late days | Enter -2 as late days on a return | Error; asked again | `Invalid numeric value entered!!! Please try again.`, then the prompt again | Pass |
| 15 | Invalid menu option | Enter 9 at the menu | Error; menu shown again | `Invalid choice entered!! Please try again` | Pass |
| 16 | Full member array | Register 10 members (IDs 301-310), then try an 11th (ID 311) | Rejected; nothing stored | `Sorry!! Library is full with registered members`; member list still shows 10 members | Pass |
