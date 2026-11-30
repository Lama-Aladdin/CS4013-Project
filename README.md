# UL Student Records System (CS4013 Project)

A command-line student records system for the University of Limerick, written in Java. It stores students, programmes, modules and results in CSV files, calculates QCAs, produces transcripts, and runs exam boards that decide whether each student can progress, based on the UL Handbook of Academic Regulations 2026/27.

Group members: Hira, Hugh, Lama

## What you need

- Java 17 or newer (we used JDK 21)
- VS Code with the Java extensions, or IntelliJ, or just a terminal

## How to run it

The program has to be run from the **main project folder** (the one with `csv/` and `src/` in it), because it reads the data from `csv/`.

**In VS Code:** open the project folder, open `src/cli/Main.java` and click **Run** above the `main` method.

**In IntelliJ:** mark `src` as the sources root, then run `cli.Main`. Make sure the working directory is the project folder.

**From a terminal (Mac/Linux):**

```
javac -d out $(find src -name "*.java")
java -cp out cli.Main
```

**From a terminal (Windows PowerShell):**

```
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out cli.Main
```

## Logging in

When it starts, choose whether you are a student, a faculty member or a department, then type your ID. Here are some IDs from the test data you can use:

| Log in as | ID | What to try |
|---|---|---|
| Department | `CSIS` | Option 5 (hold an exam board) for year `2026/27`, semester `2` shows every type of decision |
| Department | `MATH` | Smaller department, good for adding a student or module |
| Faculty | `F001` (Mary Byrne) | Submit results for `CS4013`, or look up any transcript |
| Student | `24100001` | A strong student, progresses |
| Student | `24100002` | Has a D1 that gets compensated |
| Student | `24100003` | Two F grades, so annual repeats |
| Student | `24100005` | Repeated a module, so the repeat grade is capped at C3 in the QCA |
| Student | `24100007` | MSc student who passed the dissertation, eligible for the award |

Type `0` in any menu to exit. Everything is saved back to the CSV files when you exit.

## What each user can do

- **Students** can view their transcript, their QCA for a semester, their overall QCA, and their progression status.
- **Faculty** can list the modules they teach, submit results for those modules, and look up any student's transcript.
- **Departments** can add students, programmes and modules, register a student on a programme, hold an exam board, and list the students who didn't meet the minimum standard.

## Test data

All the data is in the `csv/` folder:

- `departments.csv`, `faculty.csv`, `programmes.csv`, `modules.csv`
- `students.csv` and `enrolments.csv` (which student is on which programme)
- `results.csv` (each student's grades)

The results were chosen so that an exam board shows every outcome: progress, compensation, annual repeats, repeat year, a failed dissertation, and research students who passed or failed their annual review.

## Running the tests

The JUnit tests are in `test/` and the JUnit jar is in `lib/`.

```
javac -d out -cp lib/junit-platform-console-standalone-6.1.3.jar $(find src test -name "*.java")
java -jar lib/junit-platform-console-standalone-6.1.3.jar execute -cp out --scan-class-path
```

## Other files

- `docs/javadoc/index.html`: the Javadoc documentation (open it in a browser)
- `docs/UML.drawio`: the full class diagram (open it at app.diagrams.net)
- `docs/`: CRC cards and each member's UML drafts
- `assumptions.md`: which handbook rules we implemented and what we assumed