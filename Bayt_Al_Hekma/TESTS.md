# Tests

| Case | What I tried | Expected | Actual |
| --- | --- | --- | --- |
| 1 | Sara (101) borrowed Book 201 and returned it 6 days late | Book becomes available, Sara goes back to 0/3, fee is EGP 3.00 | Worked as expected, printed Late fee EGP 3.00 and updated both records |
| 2 | Sara (101) borrowed Magazine 202 and returned it with 0 late days | Fee is EGP 0.00 and both records update | Printed Late fee EGP 0.00, item available and Sara at 0/3 |
| 3 | Sara (101) held DVD 203, then Omar (102) tried to borrow it | Reject borrow and keep records unchanged | Printed Item ID 203 is already borrowed by Member ID 101, nothing changed |
| 4 | Sara (101) held Book 201, then Omar (102) tried to return it | Reject return and print no fee | Printed Item ID 201 is held by Member ID 101 not Member ID 102, no fee printed |
| 5 | Sara (101) borrowed 3 items then tried to borrow a 4th | Reject 4th borrow | Printed Sara reached the borrowing limit 3/3 |
| 6 | Omar (102) borrowed 5 items then tried to borrow a 6th | Reject 6th borrow | Printed Omar reached the borrowing limit 5/5 |
| 7 | Returned Magazine 202 with 4 late days | Fee is EGP 1.00 | Printed Late fee EGP 1.00 |
| 8 | Returned DVD 203 with 10 late days | Fee is EGP 10.00 | Printed Late fee EGP 10.00 |
| 9 | Typed abc in menu and letters in ID field | Show message and keep running without crashing | Printed Please enter a valid number and returned to menu |
| 10 | Tried duplicate ID 101, duplicate ID 201, and adding an 11th item | Reject all and store nothing | Printed already exists / Catalogue is full, nothing added |
| 11 | Entered blank title on add item | Reject and do not save partial item | Printed Text cannot be blank and item was not saved |
