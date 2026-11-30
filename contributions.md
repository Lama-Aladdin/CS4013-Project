# Contributions – Hira

**Planning and design**
- Set up the group plan, task split and session checklists
- CRC cards for Person, Department, the programme types, Menu, the menus and Main; fixed the class list to match the CRC cards
- UML diagram for people, programmes, Enrolment and menus; merged final diagram (docs/UML.drawio)

**Code (src/)**
- model: Person, Student, Faculty, Department, Programme, UndergradProgramme, TaughtPostgradProgramme, ResearchProgramme, Enrolment
- csv: CsvRepository<T>, StudentRepository, DepartmentRepository, FacultyRepository, ProgrammeRepository, EnrolmentRepository; linked results to students in ResultRepository
- service: RecordsSystem
- cli: Menu, Main; integrated StudentMenu, FacultyMenu and DepartmentMenu

**Data and documentation**
- CSV test data for departments, faculty, programmes, students, enrolments; final modules and results data
- Javadoc on all my classes and the generated Javadoc (docs/javadoc)
- README.md help file, my section of assumptions.md

AI use for all of the above is recorded in ai-log.md.

# Contributions – Hugh

**Planning and design**
- CRC cards for Module, Grade, AttemptType, ModuleResult, QCACalculator and Transcript
- UML draft for modules, grades, QCA and transcripts (UML-hugh.drawio)

**Code (src/)**
- model: Grade, AttemptType, Module, ModuleResult (including the C3 cap on annual repeats, Handbook 2026/27 section 3.2.6.1), InvalidGradeException, QCACalculator (semester, cumulative, award and residual QCA), Transcript
- csv: ModuleRepository, ResultRepository

**Data and documentation**
- First version of the modules and results CSV files
- QCA and grading section of assumptions.md

# Contributions – Lama

**Planning and design**
- Class list and CRC cards, including the progression rule cards based on the Handbook of Academic Regulations 2026/27
- UML draft for the progression and awards classes (UML-lama.drawio)

**Code (src/)**
- model: ProgressionStatus, ProgressionDecision, AwardClass
- rules: ProgressionRule (interface), UndergradProgressionRule, TaughtPostgradProgressionRule, ResearchProgressionRule, ExamBoard

**Testing**
- AwardClassTest, UndergradProgressionRuleTest, ExamBoardTest (19 tests, all passing)

**Documentation**
- Progression rules section of assumptions.md (Handbook 2026/27 sections 3.3.6.2 and 3.3.7.2, and Chapter 5)
