# Grades — Project Overview

## 1. Project Presentation

**Application Name:** Grades  
**Project Type:** Android Mobile Application  
**Project:** G3 — Projet 5 bis : Gestion des Moyennes Étudiant  
**Team Size:** 4 Students

Grades is a mobile application designed to help university students consult, manage, and track their academic grades.

The application provides a catalogue of academic specialities and programmes containing semesters, teaching units, modules, coefficients, and evaluation structures.

Students can enter and modify their grades, automatically calculate module and semester averages, and follow their academic performance throughout their university studies.

The application also provides account management, academic records, grade history, favourites, and academic alerts.

## 2. Context and Problem Statement

University students regularly calculate their averages using different grades, coefficients, and evaluation systems.

These calculations can become difficult to manage manually, particularly when modules have different evaluation structures, such as continuous assessment, practical work, and final examinations.

Furthermore, keeping track of previous academic results and monitoring academic progression can require additional organization.

**Problem Statement:**

How can we simplify university grade management and automatic average calculations while allowing students to preserve their academic results and monitor their academic progression through an accessible mobile application?

## 3. Proposed Solution

The proposed solution is Grades, an Android application that combines academic programme consultation, grade management, and automatic average calculations.

Students can explore academic programmes, enter and modify grades, and immediately view updated averages.

Registered students can additionally manage their personal profiles, preserve their academic records, consult their grade history, and receive alerts about missing or eliminatory grades.

The application is designed to provide a simple and organized experience adapted to smartphones.

## 4. Project Objectives

### 4.1 General Objective

Develop a mobile application that simplifies academic grade management and automates university average calculations.

### 4.2 Functional Objectives

The application aims to:

1. Allow users to search for and explore academic specialities and programmes.
2. Allow users to enter, modify, and delete grades.
3. Calculate module, teaching-unit, semester, and annual averages automatically.
4. Support different evaluation structures, including TD, TP, and examinations.
5. Allow users to save and manage favourite programmes.
6. Preserve registered students' academic records across academic years.
7. Provide grade history and academic alerts.
8. Allow registered students to manage their personal and academic information.
9. Provide a mechanism for reporting problems and suggesting improvements.

### 4.3 Educational Objectives

The project also aims to:

- Apply UML concepts studied during the course.
- Practise software requirements analysis and modelling.
- Design structural, behavioural, and architectural diagrams.
- Understand the relationship between UML models and Java implementation.
- Practise partial code generation from UML.
- Develop teamwork and project-management skills.
- Use Git and GitHub for collaborative development.
- Practise software testing and validation.

## 5. Project Scope

The project scope defines the functionalities included in the initial version and the features deliberately excluded.

### 5.1 Included in the Project

- Android mobile application.
- Academic speciality and programme catalogue.
- Search and consultation of academic programmes.
- Semester, teaching-unit, and module consultation.
- Grade entry, modification, and deletion.
- Automatic weighted-average calculations.
- Favourites management.
- Student registration and authentication.
- Personal academic records.
- Grade history.
- Academic alerts.
- Account preferences.
- Problem reporting.
- Local data persistence.

### 5.2 Outside the Initial Scope

- Moderator dashboard.
- Teacher and university administration accounts.
- Online synchronization between multiple devices.
- Complex cloud infrastructure.
- Online payment systems.
- Automatic retrieval of official university grades.
- Advanced enterprise-level security infrastructure.

Academic programmes will initially be prepared and maintained by the development team.

The initial version focuses on local application functionality rather than requiring a remote backend server.

## 6. Main User Types

The application identifies two principal user types.

### 6.1 Guest

A guest can use the main academic and calculation features without creating an account.

Available actions include:

- Search and consult academic programmes.
- View semesters and modules.
- Enter, modify, and delete grades.
- Calculate academic averages.
- Save and consult favourites locally.
- Submit a problem report or suggestion.

The grade-calculation functionality remains available without authentication.

### 6.2 Registered Student

A registered and authenticated student can access all guest functionalities, in addition to personal account features.

These include:

- Managing personal information.
- Managing academic information.
- Consulting personal academic records.
- Consulting grade history.
- Viewing academic alerts.
- Modifying account preferences.
- Deleting the account.
- Logging out.

The application distinguishes between independent calculations and the student's personal academic records.

## 7. Main Functional Areas

The application is organized around four main navigation sections.

### 7.1 Spécialités

The default section when the application opens.

It allows users to search for academic specialities and programmes and consult their academic structures.

### 7.2 Favoris

Allows users to save, search, consult, and remove favourite programmes.

### 7.3 My Account

Provides access to personal account functionalities after successful authentication.

It includes profile management, academic records, grade history, alerts, and account settings.

### 7.4 À Proposer

Allows users to report application problems, incorrect academic information, calculation errors, missing modules, and suggestions for improvement.

No separate moderator interface is included in the initial version.

## 8. Academic Grade Management

Grades allows users to enter their grades directly inside the semester overview.

Each module can contain the evaluation fields applicable to its academic structure, such as:

- TD (Travaux Dirigés).
- TP (Travaux Pratiques).
- Examination.

Each module also has a coefficient, credits, and a calculated average.

The application performs automatic calculations when a grade is entered or modified.

It calculates:

1. Module averages.
2. Teaching-unit averages.
3. Semester averages.
4. Annual averages.

The calculation weights must remain configurable because different modules or programmes may use different evaluation structures.

The application also checks for missing grades and eliminatory grades when applicable.

## 9. Technical Decisions and Development Environment

The technologies were selected according to the project's requirements, the team's existing knowledge, and the need to connect UML modelling with implementation.

| Category | Selected Technology | Purpose |
|---|---|---|
| Mobile Platform | Android | Target platform |
| Development Environment | Android Studio | Application development and debugging |
| Programming Language | Java | Application logic and functionality |
| Interface Design | XML Layouts | Android user-interface definition |
| Database | SQLite | Local structured data storage |
| Database Access | Room | Abstraction layer over SQLite, as specified in the project plan |
| Architecture Pattern | MVC | Separation of application responsibilities |
| UML Modelling | StarUML | Design and modelling of UML diagrams |
| Build System | Gradle | Project building and dependency management |
| Version Control | Git | Tracking source-code changes |
| Code Hosting | GitHub | Shared repository and collaboration |
| Project Management | Trello | Task organization and progress tracking |

### 9.1 Android Studio

Android Studio is the main development environment used to create and manage the Android application.

It provides tools for Java development, interface design, application compilation, debugging, and emulator testing.

### 9.2 Java

Java is used to implement the application's internal logic and functionality.

It is suitable for implementing calculation methods, data processing, application operations, and the classes represented in UML diagrams.

The choice was influenced by the team's familiarity with Java and the programming concepts studied during the course.

### 9.3 XML Layouts

XML is used to define the Android application interfaces.

It describes the visual structure of screens and their interface components, while Java handles the associated application behaviour.

### 9.4 SQLite

SQLite is selected for local data persistence.

It allows the application to store structured information directly on the smartphone, including grades, student information, favourites, and academic records.

The project plan specifies Room as an abstraction layer over SQLite.

### 9.5 MVC Architecture

The application follows the Model–View–Controller (MVC) architectural pattern.

MVC separates the application's responsibilities into three main components:

**Model**

Represents the application's data and core logic.

It includes academic structures, student information, grades, and the operations required for calculations and data management.

**View**

Represents the user interface.

In Grades, XML layouts define the visual elements displayed to the user.

**Controller**

Coordinates interactions between the View and the Model.

It receives user actions, invokes the appropriate operations, and updates the interface according to the resulting data.

The purpose of MVC is to separate responsibilities and make the application easier to organize, understand, and maintain.

### 9.6 StarUML

StarUML is used to create the UML diagrams required for the project.

It supports the modelling of system requirements, behaviour, class structures, and software architecture.

It is also selected because the project requires connecting UML models with Java implementation through code generation.

### 9.7 Git and GitHub

Git is used for version control and tracking modifications to project files.

GitHub hosts the shared project repository and provides a common environment for team collaboration.

It is used to:

- Share application source code.
- Store project documentation.
- Maintain UML diagrams.
- Track modifications.
- Integrate individual contributions.
- Preserve previous versions of the project.

The Chef de projet supervises the repository and handles final integration.

### 9.8 Trello

Trello is used to organize tasks and monitor project progress.

It provides a visual workflow that allows team members to identify assigned tasks and follow their development status.

## 10. Project Organization and Methodology

The team follows a simplified Agile/Scrum-inspired organization adapted to a four-student university project.

Work is divided into successive phases:

1. **Analysis and Requirements:** Understanding the project, defining its scope, identifying actors, and preparing requirements.
2. **UML Modelling:** Designing use-case, sequence, activity, class, package, component, and deployment diagrams.
3. **Implementation:** Developing the Android application, implementing calculations, and integrating local data persistence.
4. **Testing and Validation:** Executing test cases, identifying errors, and verifying application behaviour.
5. **Final Integration:** Integrating the application, documentation, UML diagrams, and test results.

### 10.1 Trello Workflow

Tasks are organized using the following columns:

`BACKLOG → TO DO → IN PROGRESS → REVIEW → DONE`

Each task card identifies its name, responsible team member, expected result, deadline, and current status.

### 10.2 GitHub Collaboration

All team members work with the same shared repository.

The Chef de projet manages the repository structure and final integration.

Team members should retrieve the latest changes before pushing their own modifications and avoid editing the same file simultaneously whenever possible.

## 11. Team Roles and Responsibilities

The project is organized around four principal roles.

### Student 1 — Chef de projet

Main responsibilities:

- Coordinate the project.
- Organize and distribute tasks.
- Supervise team progress.
- Manage Trello and GitHub.
- Prepare project documentation.
- Supervise UML deliverables.
- Lead implementation.
- Integrate the final application and documentation.

### Student 2 — Analyste

Main responsibilities:

- Analyse project requirements.
- Identify application actors.
- Prepare functional requirements.
- Design the general use-case diagram.
- Prepare use-case specifications.
- Contribute to activity modelling.

### Student 3 — Architecte concepteur

Main responsibilities:

- Design sequence diagrams.
- Prepare the state-transition diagram.
- Design the package diagram.
- Prepare class diagrams.
- Design component and deployment diagrams.
- Ensure consistency between UML diagrams.

### Student 4 — Testeur

Main responsibilities:

- Prepare and execute test cases.
- Verify grade validation.
- Verify module, semester, and annual calculations.
- Test database persistence.
- Verify application navigation.
- Record errors and report failed tests.

Students 2 and 3 collaborate on analysis and architectural modelling. The Chef de projet supervises the overall work and final integration.

## 12. Testing and Validation

Testing is an important part of the development process.

The project includes a manual test checklist covering the principal application functionalities.

The tests are organized into the following categories:

- Grade input and validation.
- Module average calculations.
- Semester average calculations.
- Annual average calculations.
- Database storage and persistence.
- Authentication.
- Interface navigation.

Each test records its identifier, expected result, actual result, status, and additional observations.

The objective is to verify that the implemented application behaves according to the defined requirements and academic calculation rules.

## 13. Important Project Principles

The following principles guide the design and implementation of Grades:

- Guests must be able to use the main calculation functionalities without registering.
- Personal account functionalities require authentication.
- Grade entry and semester consultation are integrated into the same interface.
- Independent calculations remain separate from personal academic records.
- Previous academic records must be preserved for registered students.
- Grade calculations must support different evaluation structures.
- Missing grades must not automatically be treated as zero.
- Academic programmes are initially maintained by the development team.
- Local persistence is used instead of requiring a complex remote infrastructure.
- The application must remain simple and adapted to smartphone use.

## 14. Conclusion

Grades aims to provide a practical mobile solution for managing university grades and calculating academic averages.

The project combines requirements analysis, UML modelling, application architecture, Java development, local database management, and software testing.

It also provides an opportunity to practise collaborative software development through Git, GitHub, and Trello.

The final evaluation of the project will consider the implemented functionalities, the consistency of the UML models, the quality of the application, and the results of testing and validation.

*This conclusion can be updated after the final implementation and testing phases.*
