[Test_Cases.md](https://github.com/user-attachments/files/37020735/Test_Cases.md)
# Grades — Test Cases

**Project:** G3 — Projet 5 bis : Gestion des Moyennes Étudiant  
**Application:** Grades  
**Test set:** 40 manual functional test cases  
**Report date:** 30 December 2026  
**Test environment:** Android application; data is handled internally by the application/device. The tested workflows do not depend on an external online server.

## 1. Purpose

This document defines 40 focused manual test cases for the current Grades application. The tests cover the main student journey, favourites, academic programme consultation, grade management, calculations using the Algerian university programme structure, local data handling, accounts, history, alerts, and the settings that are not yet functional.

The PASS/FAIL statuses reflect the project lead's own testing and confirmation. The only known failing tests are the two notification controls, Light Mode, Dark Mode, and language switching.

## 2. Calculation rules

The calculation depends on the evaluation components configured for each module:

| Components that apply to the module | Calculation weights |
|---|---|
| TD + TP + Exam | TD 20% + TP 20% + Exam 60% |
| TD + Exam | TD 40% + Exam 60% |
| TP + Exam | TP 40% + Exam 60% |
| Exam only | Exam 100% |

A component that does not belong to a module's evaluation structure is not included. However, when an applicable grade is left empty, that missing grade is treated as **0** in the calculation.

### Reference calculations

**TD + Exam:** TD = 14, Exam = 12  
`14 × 0.40 + 12 × 0.60 = 12.8`

**TP + Exam:** TP = 14, Exam = 12  
`14 × 0.40 + 12 × 0.60 = 12.8`

**TD + TP + Exam:** TD = 16, TP = 14, Exam = 11  
`16 × 0.20 + 14 × 0.20 + 11 × 0.60 = 12.6`

**Exam only:** Exam = 15  
`15 × 1.00 = 15.0`

**Missing applicable grade:** TD = 14, Exam left empty (treated as 0)  
`14 × 0.40 + 0 × 0.60 = 5.6`

### Algerian LMD teaching-unit examples

The teaching-unit (UE) average is calculated using the module coefficients:

`UE average = Σ(module average × module coefficient) ÷ Σ(module coefficients)`

**UE Fondamentale 1 (UEF1):**

| Module | Module average | Coefficient |
|---|---:|---:|
| Analyse | 12.8 | 3 |
| Algèbre | 14.2 | 2 |

`(12.8 × 3 + 14.2 × 2) ÷ (3 + 2) = 13.36`

**UE Fondamentale 2 (UEF2):**

| Module | Module average | Coefficient |
|---|---:|---:|
| Algorithmique | 12.6 | 3 |
| Structure Machine | 12.4 | 2 |

`(12.6 × 3 + 12.4 × 2) ÷ (3 + 2) = 12.52`

## 3. Test cases

| ID | Area | Test / Action | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC01 | Application launch | Open Grades. | The application opens and displays its main screen. | Main screen displayed correctly. | **PASS** |
| TC02 | Guest access | Use the application without signing in. | The guest can access the main catalogue and grade-calculation features without creating an account. | Guest access and the main calculation workflow work. | **PASS** |
| TC03 | Favourites | As a guest, add a programme to favourites, open the favourites list, and remove the programme. | The programme is added to favourites, appears in the list, and can be removed. | Adding, displaying, and removing favourites work. | **PASS** |
| TC04 | Main navigation | Navigate between Spécialités, Favoris, My Account, and À Proposer. | The sections open correctly; My Account remains restricted when the user is not authenticated. | Main navigation works as expected. | **PASS** |
| TC05 | Programme consultation | Search for and open a programme. Consult its semesters, teaching units (UE), and modules. | The selected programme and its academic structure are displayed. | Programme, semesters, UEs, and modules are displayed correctly. | **PASS** |
| TC06 | Semester selection | Switch between Semester 1 and Semester 2 in an opened programme. | The selected semester's modules and grade table are displayed. | Semester selection works. | **PASS** |
| TC07 | Module evaluation structure | Consult modules with different assessment configurations. | Each module displays the grade fields that apply to it (TD, TP, and/or Exam). | The applicable grade fields are displayed. | **PASS** |
| TC08 | Grade entry | Enter a valid grade in an applicable module field. | The grade is accepted and displayed in the selected field. | Grade entry works. | **PASS** |
| TC09 | Grade modification | Change a grade that has already been entered. | The new grade is displayed and the related average is recalculated. | Grade modification and recalculation work. | **PASS** |
| TC10 | Individual grade deletion | Delete one selected grade. | Only the selected grade is removed. | The selected grade is removed. | **PASS** |
| TC11 | Delete all grades | Use the Delete All Grades action. | The grades in the selected calculation context are cleared. | Delete All Grades works. | **PASS** |
| TC12 | Module calculation — TD + Exam | Calculate a module with TD = 14 and Exam = 12. | The module average is 12.8 (40% TD and 60% Exam). | The displayed result matches 12.8. | **PASS** |
| TC13 | Module calculation — TP + Exam | Calculate a module with TP = 14 and Exam = 12. | The module average is 12.8 (40% TP and 60% Exam). | The displayed result matches 12.8. | **PASS** |
| TC14 | Module calculation — TD + TP + Exam | Calculate a module with TD = 16, TP = 14, and Exam = 11. | The module average is 12.6 (20% TD, 20% TP, and 60% Exam). | The displayed result matches 12.6. | **PASS** |
| TC15 | Module calculation — Exam only | Calculate a module whose only applicable evaluation is the examination, with Exam = 15. | The examination represents 100% of the module grade; the module average is 15.0. | The displayed result matches 15.0. | **PASS** |
| TC16 | Module calculation — component not applicable | Open a module whose evaluation structure does not include TP. | No TP grade is required; the module is calculated using only its configured evaluation components. | The module is handled using its applicable evaluation structure. | **PASS** |
| TC17 | Algerian LMD calculation — UEF1 | Calculate UEF1 using Analyse = 12.8 (coefficient 3) and Algèbre = 14.2 (coefficient 2). | The coefficient-weighted UEF1 average is 13.36. | The displayed UE average matches 13.36. | **PASS** |
| TC18 | Algerian LMD calculation — UEF2 | Calculate UEF2 using Algorithmique = 12.6 (coefficient 3) and Structure Machine = 12.4 (coefficient 2). | The coefficient-weighted UEF2 average is 12.52. | The displayed UE average matches 12.52. | **PASS** |
| TC19 | Instant calculation | Change a grade after the module average is displayed. | The displayed module average updates after the grade is changed. | The average updates correctly. | **PASS** |
| TC20 | Semester average | Consult the semester average after entering the module results. | The semester average is calculated and displayed using the application's configured coefficients and academic structure. | The semester average is calculated and displayed. | **PASS** |
| TC21 | Annual average | Consult the annual summary when the semester results are available. | The annual average is calculated and displayed using the application's configured annual rule. | The annual average is calculated and displayed. | **PASS** |
| TC22 | Missing applicable grade | Enter TD = 14 and leave the applicable Exam field empty in a TD + Exam module. | The empty Exam grade is treated as 0; the module average is 5.6. | The missing applicable grade is treated as 0 and the result matches 5.6. | **PASS** |
| TC23 | Grade validation — minimum | Enter grade 0. | Grade 0 is accepted. | Grade 0 is accepted. | **PASS** |
| TC24 | Grade validation — maximum | Enter grade 20. | Grade 20 is accepted. | Grade 20 is accepted. | **PASS** |
| TC25 | Grade validation — negative value | Enter a negative grade. | The invalid grade is rejected. | Negative grade is rejected. | **PASS** |
| TC26 | Grade validation — above maximum | Enter a grade greater than 20. | The invalid grade is rejected. | A grade above 20 is rejected. | **PASS** |
| TC27 | Grade validation — non-numeric input | Attempt to enter letters or other non-numeric text in a grade field. | Non-numeric input is rejected or prevented from being stored as a grade. | Non-numeric input is rejected. | **PASS** |
| TC28 | Local data persistence | Enter or modify grades, close the application, and reopen it. | Previously saved grades remain available. | Grades remain available after reopening. | **PASS** |
| TC29 | Profile management | Modify profile information and save the changes. | The updated profile information is retained and displayed. | Profile changes are saved correctly. | **PASS** |
| TC30 | Academic records | Consult personal academic records and perform an independent calculation for another programme. | Personal academic records remain separate from independent calculations. | Personal records and independent calculations remain separate. | **PASS** |
| TC31 | Grade history | Perform a grade-related action and open Grade History. | The corresponding activity appears in the history. | The activity appears in Grade History. | **PASS** |
| TC32 | Academic alerts | Open the alerts area when an applicable academic alert exists. | The relevant academic alert is displayed. | The relevant academic alert is displayed. | **PASS** |
| TC33 | Registration and password hashing | Create an account with valid information and verify the application's local password-handling mechanism. | The account is created and the password is processed using the application's simple hashing mechanism rather than being stored as readable plaintext. | Account creation works and the application's simple hashing mechanism is used. | **PASS** |
| TC34 | Authentication | Sign in with correct credentials, then attempt sign-in with an incorrect password. | Correct credentials grant access; incorrect credentials are rejected. | Correct sign-in succeeds and incorrect credentials are rejected. | **PASS** |
| TC35 | Session handling | Log out and then try to access My Account without signing in again. | The session ends and My Account is restricted until the user signs in again. | Logout and the guest restriction work. | **PASS** |
| TC36 | Notifications — ON | Enable notifications in account preferences. | Enabling the option should activate notification behaviour. | The ON control does not activate notification behaviour in the current version. | **FAIL** |
| TC37 | Notifications — OFF | Disable notifications in account preferences. | Disabling the option should stop notification behaviour. | The OFF control does not control notification behaviour in the current version. | **FAIL** |
| TC38 | Appearance — Light Mode | Select Light Mode in account preferences. | The application interface should switch to the light appearance. | The interface does not switch to Light Mode. | **FAIL** |
| TC39 | Appearance — Dark Mode | Select Dark Mode in account preferences. | The application interface should switch to the dark appearance. | The interface does not switch to Dark Mode. | **FAIL** |
| TC40 | Language | Select another available application language. | The interface text should change to the selected language. | The interface language does not change. | **FAIL** |

## 4. Status meanings

- **PASS:** the project lead reports that the test was tried and behaved as expected.
- **FAIL:** the feature is known not to work in the current version.

The consolidated execution summary and known limitations are provided in `Test_Report.md`.
