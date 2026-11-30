# Assumptions

This file lists the assumptions and simplifications made when implementing
the UL Handbook of Academic Regulations and Procedures 2026/27. Not every
regulation is implemented; each section covers one part of the system.

## Progression rules (Lama)

1. **Automated exam board decisions.** The handbook leaves outcomes to the
   Faculty Examination Board's discretion (SP 3.3.6.2). The system applies
   them in a fixed order:
   - residual QCA below 2.00 → repeat the year
   - 4 or fewer modules to repeat → annual repeats
   - more than 4 modules to repeat → repeat the year
2. **Residual QCA** is the QCA calculated without deficient and D1 modules.
   Since every remaining grade is C3 (2.00) or higher, it is only below 2.00
   when no module has been passed.
3. **Compensation.** A D1 is compensated when the cumulative QCA is at least
   2.00 and there are no deficient grades. If the standard is not met, D1
   modules are added to the repeat list.
4. **Link-in repeats** (SP 3.3.7.2, after annual repeats) are not automated.
5. **Termination** is never decided automatically; it is left as a manual
   exam board decision.
6. **Research students** are assessed by an annual review module graded
   P or N, using the most recent review result. The handbook (Chapter 5)
   uses panel review instead.
7. For research students, **only the annual review module is graded P/N**.
8. **Taught postgraduate** students follow the same repeat rules as
   undergraduates when the minimum standard is not met.
9. If the **dissertation** is the only problem, only the dissertation is
   repeated; other D1 grades remain compensated.
10. A dissertation **not yet taken** only blocks progression in the final
    year of the programme.
11. Each taught postgraduate programme stores its **dissertation as a
    module code**, matching how the CSV files reference modules.
12. Students with **no recorded results** are not reviewed by the exam board.
13. An exam board only reviews students whose programme belongs to **its
    own department**.
14. QCAs are **rounded to 2 decimal places** before progression and award
    classification.

## QCA and grading (Hugh)

_Written by Hira from the code, as Hugh was unavailable at submission._

1. **QCA** = total quality points ÷ quality credits, rounded to 2 decimal places.
   Grades that don't count in the QCA (P, I, I2, M, N) are left out.
2. **Repeated modules:** only the best attempt per module is used. Annual repeat
   grades are capped at C3 (Handbook 2026/27, section 3.2.6.1).
3. **Award QCA:** Year 1 is excluded, Year 2 counts once and Years 3+ count
   twice (the 1:2:2 weighting).
4. **Residual QCA** leaves out deficient grades and D1, and is used by the
   progression rules.
5. **Semester QCA** counts every attempt in that semester, including repeats.

## People, programmes, data and menus (Hira)
1. **IDs are text, not numbers.** Student, faculty and department IDs are
   stored as Strings because they are labels, not values to calculate with.
2. **Current enrolment.** A student's current enrolment is their most recent
   one. New results are attached to it.
3. **Academic year** is worked out as start year + (year of study − 1), so a
   student who started in 2025/26 and is in year 2 is in 2026/27. Repeat years
   are not tracked separately.
4. **Repeat grades.** When a module is attempted more than once, the higher
   grade stands, with annual repeats capped at C3 (Handbook 3.2.6.1).
5. **Departments do the admin.** There is no separate admin user; a department
   adds students, programmes and modules and registers students.
6. **Lecturers** are linked to modules by their full name, so a faculty member
   can only submit results for modules listing them as lecturer.
7. **Taught postgraduate dissertations** are stored as a module code
   (e.g. CS6999) in programmes.csv.
8. **CSV files** use commas as separators, so no value may contain a comma.
   Data is saved back to the CSV files only when the user exits normally.
