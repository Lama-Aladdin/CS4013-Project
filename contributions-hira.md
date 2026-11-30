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
