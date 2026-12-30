# Grades — Student Average Management

**Grades** is an Android application developed as part of the university project **G3 — Projet 5 bis : Gestion des Moyennes Étudiant**. It helps students explore academic programmes, enter and manage their grades, and calculate academic averages.

## Main Features

- Browse and search academic specialities and programmes.
- Consult semesters, teaching units, modules, coefficients, and evaluation components.
- Enter, modify, and delete grades directly in the semester view.
- Calculate module, teaching-unit, semester, and annual averages.
- Save and manage favourite programmes.
- Use the main grade-calculation features without creating an account.
- Create an account and manage personal academic information.
- Consult academic records, grade history, and academic alerts.
- Report incorrect academic information, application errors, or suggestions.

## Technology Stack

| Area | Technology | Purpose |
|---|---|---|
| Platform | Android | Mobile application platform |
| Development environment | Android Studio | Application development and debugging |
| Programming language | Java | Application logic and calculations |
| User interface | XML layouts | Android screen layouts |
| Local data storage | SQLite | Storing application data on the device |
| Architecture pattern | MVC (Model–View–Controller) | Separating data and logic, interface, and interaction handling |
| Build system | Gradle | Building the Android application |
| UML modelling | StarUML | Designing and documenting UML models |
| Version control | Git and GitHub | Source-code and documentation collaboration |
| Task management | Trello | Organizing team tasks and progress |

The application is designed around local data storage and does not require a remote online server for its main functionality.

## Project Structure

```text
Grades/
├── app/                         # Android application source code and resources
├── gradle/                      # Gradle wrapper files
├── Documentation/
│   ├── Project_Overview.md       # Project purpose, scope, decisions, and organization
│   └── Testing/
│       ├── Test_Cases.md         # Functional test cases
│       └── Test_Report.md        # Test results and known limitations
├── UML/
│   ├── UseCases/                 # Use-case diagram and specifications
│   ├── Sequences/                # Sequence diagrams
│   ├── Activities/               # Activity diagrams
│   ├── Classes/                  # Class diagrams
│   ├── Packages/                 # Package diagram
│   └── Architecture/             # Component and deployment diagrams
├── README.md
└── .gitignore
```

Some UML folders may remain empty until the corresponding diagrams are completed and added by the team.

## Opening the Android Project

1. Clone or download this repository.
2. Open Android Studio.
3. Select **Open** and choose the repository's root `Grades` folder—the folder containing `settings.gradle` or `settings.gradle.kts`.
4. Allow Android Studio to sync the Gradle project.
5. Select an Android emulator or connect an Android device, then run the application.

The exact SDK and build requirements are determined by the Gradle configuration included in the repository.

## Testing

The current functional test documentation is available in `Documentation/Testing/`:

- `Test_Cases.md` lists the 40 test cases and their expected and observed results.
- `Test_Report.md` summarizes the test execution and known limitations.

The current known unfinished settings are notification controls, Light Mode, Dark Mode, and language switching. Their status is recorded in the test report.

## Team and Project Organization

The project is developed by a team of four students. Work is organized using Trello, while Git and GitHub are used to share changes and integrate the application, documentation, and UML deliverables.

For a detailed explanation of the project objectives, scope, architecture decisions, tools, and team responsibilities, see [`Documentation/Project_Overview.md`](Documentation/Project_Overview.md).

---

*University software-engineering project — Grades.*
