# AI Use Log

Each member records their own AI use below: the date, what they asked, what they used, and what they changed.

## Hira

| Date | What I asked Claude (AI) for | What I used | What I changed / checked myself |
|---|---|---|---|
| 09 Nov 2026 | Explain the brief, plan the project, split tasks between three people | The session plan and task split | Adjusted the plan to our group and schedule |
| 18 Nov 2026 | Help turning our class list into CRC cards, explanations of interfaces, menus and custom exceptions | Suggested CRC card wording and class list changes | Discussed with the group and edited the cards |
| 21 Nov 2026 | Review our CRC cards and split the next four days of tasks | Suggested fixes to the cards and the task split | Applied the fixes I agreed with |
| 22 Nov 2026 | A first draft of my UML diagram (people, programmes, menus) | The generated draw.io draft | Reviewed it and edited it |
| 28 Nov 2026 | A step-by-step tutorial for Person, Student, Faculty, Department, Programme and its types, and Enrolment, with reference code containing deliberate mistakes | Explanations, hints and corrected versions of my code | Wrote my own attempts first, then fixed them using the feedback |
| 29 Nov 2026 | Help with CsvRepository, the five repositories, RecordsSystem, Menu and Main | Working code for CsvRepository and the repositories; corrections to my RecordsSystem, Menu and Main | Wrote RecordsSystem, Menu and Main myself first; read every labelled part and committed each file separately |
| 29 Nov 2026 | Javadoc comments for all my files, and fixes for compile errors | Javadoc comments and small bug fixes (constructor order, getId, missing brackets and methods) | Checked each change and committed it |
| 30 Nov 2026 | Draft Hugh's and Lama's contributions sections | Draft text based on the code and commit history | Checked against GitHub commits; sent to Hugh and Lama to confirm |

Tool used: Claude (Anthropic).

What I have used AI (Claude) for:

Understanding the brief and the handbook, before first meeting with team.
Design: understanding how my classes fit together — how QCACalculator uses ModuleResult.getEffectiveGrade(), how Transcript wraps Enrolment, how the CSV repositories follow the CsvRepository pattern, and what fields/constructors/methods each class needs.
Code corrections and alignment written by Ai: reviewing my classes to fix issues and make sure variable names, method signatures and constructor parameters lined up correctly with teammates' code. Examples include removing D2 and adding P to Grade.java per the handbook, adding residualQCA() to QCACalculator after teammate feedback, and checking file/class names matched what RecordsSystem and Main.java expected.
Strengthen coding knowledge, test questions on my code.
Tooling help: GitHub website workflow for uploading and editing files.

## Lama

What I have used AI (Claude) for:

1. Understanding the brief and the handbook: extracting the QCA, progression and award rules from the 2026/27 handbook.

2. Design: suggesting the class structure, CRC card content, UML relationships and the package layout. It was used to compare with our design.

Code reviews of the classes I wrote: AwardClass, ProgressionStatus, ProgressionDecision, ProgressionRule, and the three progression rules.

Code written by AI, or largely by AI: a few updates in the final versions of ProgressionDecision and UndergradProgressionRule, the AwardClass Javadoc, the AwardClassTest improvements, UndergradProgressionRuleTest and ExamBoardTest, and the assumptions.md file.

Tooling help: VS Code setup, JUnit, git and draw.io.
