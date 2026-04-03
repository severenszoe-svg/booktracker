# BookTracker

This is a terminal-based Java application made for the PI 6 assignment. It stores and queries reading habit data using a SQLite database.

---

## Before you start

You need the SQLite JDBC driver in the `lib/` folder. Download it here:
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.36.0.3/sqlite-jdbc-3.36.0.3.jar

---

## Running the program

Navigate to the `booktracker/` folder in your terminal, then run:

Compile:
```
javac -cp "lib/sqlite-jdbc-3.36.0.3.jar" -d out src/booktracker/App.java src/booktracker/DataHandler.java
```

Run:
```
java -cp "out;lib/sqlite-jdbc-3.36.0.3.jar" booktracker.App
```

> On Mac or Linux swap the `;` for `:`.

The database gets created on the first run, no setup needed.

---

## Options

```
[1] Add user
[2] Reading habits of a user
[3] Rename a book
[4] Delete a habit entry
[5] Average age
[6] User count for a book
[7] Pages read in total
[8] Users with multiple books
[9] Add Name column
[0] Exit
```

---

## Tables

**User** — userID, age, gender

**ReadingHabit** — habitID, book, pagesRead, submissionMoment, user
