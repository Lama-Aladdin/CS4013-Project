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

_To be added._

## People, programmes, data and menus (Hira)

_To be added._
