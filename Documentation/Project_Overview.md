# Grades — Project Overview

> **Project type:** Android mobile application  
> **Project:** G3 — Projet 5 bis : Gestion des Moyennes Étudiant  
> **Team size:** 4 students  
> **Document status:** Working document — update it whenever an implementation decision changes.

## 1. Project Presentation

**Grades** is an Android application designed to help university students consult academic programmes, enter and manage their grades, and calculate module, semester, and annual averages.

The application brings together an academic programme catalogue, an integrated semester grade table, automatic average calculations, favourites, and personal student features such as academic records, grade history, and alerts.

## 2. Context and Problem

University students often need to calculate averages using different grades, coefficients, teaching units, and evaluation structures. These calculations can become difficult to manage manually, especially when modules do not all use the same assessment components.

Students may also find it difficult to keep their results from different academic years organized or to follow changes to their grades.

**Problem statement:** How can university students manage their grades and calculate academic averages more easily while keeping an organized record of their academic progress in a simple mobile application?

## 3. Proposed Solution

Grades provides one place to search and consult academic programmes, enter or modify grades, and view automatically calculated results. Users can use the grade calculator without creating an account. Registered students can additionally manage a personal profile and preserve their own academic records.

Grade entry is integrated directly into the semester overview: students enter grades in the relevant module rows and see the updated averages in the same interface.

## 4. Project Objectives

### General objective

Develop a mobile application that simplifies the management of university grades and the calculation of academic averages.

### Functional objectives

- Search for and consult academic specialities and programmes.
- Consult semesters, teaching units, modules, coefficients, and credits.
- Enter, modify, and delete grades.
- Support the assessment components applicable to each module, such as TD, TP, and examination grades.
- Calculate module, teaching-unit, semester, and annual averages.
- Save and manage favourite programmes.
- Allow students to create an account and manage their profile.
- Preserve personal academic records across academic years.
- Consult grade history and academic alerts.
- Submit a problem report or suggest an improvement.

## 5. Project Scope

### Included in the initial version

- Android mobile application.
- Academic speciality and programme catalogue.
- Search and consultation of programmes, semesters, units, and modules.
- Grade entry, modification, and deletion.
- Weighted-average calculations.
- Favourites.
- Student registration and authentication.
- Personal academic records.
- Grade history and alerts.
- Account preferences.
- Problem reporting.
- Local data persistence.

### Outside the initial scope

- Moderator dashboard.
- Teacher or university-administration accounts.
- Online synchronization across multiple devices.
- Complex cloud infrastructure or a remote academic server.
- Online payment systems.
- Advanced enterprise-level security.
- Automatic retrieval of official university grades.

The academic catalogue is initially prepared and maintained by the development team. Problem reports may use a simple email-based mechanism; a full backend service is not required for the initial version.

## 6. Main User Types

### Guest (Visiteur)

A guest can search and consult programmes, enter and manage grades, calculate averages, use favourites, and submit a problem report without creating an account.

### Registered Student (Étudiant inscrit)

A registered student has the guest capabilities and can also manage personal and academic information, consult personal academic records, view grade history and alerts, modify preferences, delete the account, and log out.

There is no moderator actor in the initial version.

## 7. Main Functional Areas

- **Academic Catalogue:** specialities, programmes, semesters, teaching units, and modules.
- **Grade Management:** grade entry, modification, deletion, validation, and result consultation.
- **Average Calculation:** module, teaching-unit, semester, and annual averages.
- **Favorites:** saving, searching, opening, and removing favourite programmes.
- **Account Management:** registration, sign-in, profile editing, preferences, and account deletion.
- **Academic Follow-up:** academic records, grade history, and alerts.
- **Contribution:** problem reports and improvement suggestions.

## 8. Technical Decisions and Development Environment

The following choices are documented for the project. The implementation should be checked against this list before the final report is submitted.

| Area | Selected technology / tool | Project use |
|---|---|---|
| Mobile platform | Android | Target platform for the application. |
| Development environment | Android Studio | Creating, editing, building, running, and debugging the Android project. |
| Build system | Gradle | Building the Android application and managing build dependencies. |
| Programming language | Java | Application logic, data handling, and average-calculation operations inside the Android application. |
| User interface | Android Views with XML layouts | Defining the mobile screens and their visual layout. |
| Application architecture pattern | MVC (Model–View–Controller) | Separating application data and logic, the user interface, and the code that coordinates user interactions. |
| Local database | SQLite with Room | Local structured storage. Room is the intended abstraction layer for working with the SQLite database. |
| UML modelling | StarUML | Designing the UML diagrams and preparing models for code generation where appropriate. |
| Version control | Git | Tracking changes to project files. |
| Remote repository and collaboration | GitHub | Hosting the shared repository, documentation, UML deliverables, and application source code. |
| Project and task management | Trello | Assigning tasks and following their progress. |

**MVC architecture (Model–View–Controller):** The application follows the MVC pattern to separate responsibilities:

- **Model:** represents and manages the application's data and core logic, including academic structures, grades, and average calculations.
- **View:** represents the screens and visual elements presented to the student, using Android Views and XML layouts.
- **Controller:** receives and coordinates user actions, connecting the View with the appropriate Model operations and updating what the user sees. In the Android implementation, this responsibility may be handled by the relevant Activity, Fragment, or controller classes, depending on the actual code structure.

This separation is intended to make the application easier to understand, maintain, and extend. The final report should identify the actual classes that play each role rather than assuming every Android Activity or Fragment is a separate controller.

**Architecture clarification:** Java is used for the application's internal logic; it should not be described as a separate server-side backend. The initial version is designed around local persistence on the smartphone and does not require a remote backend server.

**Database clarification:** SQLite is the local database. Room is the planned Android persistence library used as an abstraction layer over SQLite. Confirm that Room is present in the actual implementation before describing it as implemented.

## 9. Project Organization and Methodology

The team follows a simplified Agile/Scrum-style workflow suitable for a four-student university project. Trello is the selected task-management tool. The board will organize tasks through these stages:

**Backlog → To Do → In Progress → Review → Done**

Each task should identify its name, responsible team member, expected result, deadline, and current status.

GitHub is the selected shared repository for the project files. Once all collaborators have access, team members should pull the latest changes before working and before pushing their own changes. The project lead is responsible for reviewing and integrating the team's work.

## 10. Team Roles

| Team role | Main responsibility |
|---|---|
| Student 1 — Project Lead (Chef de projet) | Coordination, documentation, GitHub, implementation support, and final integration. |
| Student 2 — Analyst (Analyste) | Requirements analysis, actors, use cases, use-case specifications, and activity diagram. |
| Student 3 — Architect/Designer (Architecte concepteur) | Sequence, state-transition, package, class, component, and deployment diagrams; UML consistency. |
| Student 4 — Tester (Testeur) | Executing test cases, checking calculations and persistence, recording defects, and reporting results. |

Students 2 and 3 collaborate on analysis and architecture. The project lead coordinates the work and supports implementation. The tester validates the application against the agreed test cases and records actual results in the separate testing documentation.

## 11. Development and Validation Approach

The project work is organized into five broad phases:

1. **Analysis and requirements:** define the scope, actors, functional requirements, and use cases.
2. **UML modelling:** prepare the required behavioural, structural, and architecture diagrams.
3. **Implementation:** develop the Android interfaces, application logic, average calculations, and local persistence.
4. **Testing and validation:** execute test cases, verify calculations and persistence, record defects, and correct implementation errors.
5. **Final integration:** integrate the documentation and implementation, review the UML deliverables, and prepare the final demonstration.

Detailed test cases and execution results are maintained separately under `Documentation/Testing/`.

## 12. Important Implementation Principles

- Validate grade inputs against the applicable academic scale.
- Do not treat a missing grade as zero.
- Support different assessment structures and configurable weights where required by the programme.
- Keep independent calculations separate from a student's personal academic records.
- Preserve saved grades and personal records according to the application's persistence rules.
- Protect personal information and avoid storing passwords in plaintext.
- Confirm account deletion before removing personal information.

## 13. Related Project Folders

- `UML/` — UML diagrams and modelling files.
- `Documentation/Testing/` — test cases and the test execution report.
- `app/` — Android application source code and resources.

The repository `README.md` provides a short entry point to the project. This document is the more complete overview of the project's purpose, scope, decisions, tools, and organization.
