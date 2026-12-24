# Library Book Management System

A Java console application for three library records. Display books, return or borrow copies, check availability and change the total without changing the number on loan. Enter 0 to exit.

## Run
Open the project folder in IntelliJ IDEA, select JDK 17 or later and run src/Main.java. Alternatively, run these commands in the project folder:

```
javac -d out src/LibraryBook.java src/Main.java
java -cp out Main
```

## Step 12
Start a fresh session. Sample B has ID 2, with 6 available out of 10. Enter each row in order (menu option, ID, then amount if requested).

| Input | Expected result | Available for ID 2 |
|---|---|---|
| 2 2 2 | Accepted | 8 |
| 2 2 -2 | Rejected | 8 |
| 2 2 0 | Rejected | 8 |
| 3 2 3 | Accepted | 5 |
| 2 2 10 | Rejected | 5 |
| 3 2 6 | Rejected | 5 |
| 5 2 -1 | Rejected, total stays 10 | 5 |
| 4 999 | Book not found | 5 |
