# Grades — Test Report

**Project:** G3 — Projet 5 bis : Gestion des Moyennes Étudiant  
**Application:** Grades  
**Report date:** 30 December 2026  
**Test type:** Manual functional testing  
**Test environment:** Android application using internal/local application data handling. The tested workflows do not depend on an external online server.

## 1. Test execution summary

A total of **40 test cases** were prepared and checked according to the project lead's manual testing and confirmation.

| Result | Number | Percentage |
|---|---:|---:|
| Passed | 35 | 87.5% |
| Failed | 5 | 12.5% |
| Not executed | 0 | 0% |
| **Total** | **40** | **100%** |

The 35 passing tests cover the application workflows that the project lead confirmed as working. The only five failing tests are the two notification controls, Light Mode, Dark Mode, and language switching. No other feature is reported as failing in this test set.

## 2. Test environment and implementation notes

- **Platform:** Android.
- **Development environment:** Android Studio.
- **Programming language:** Java.
- **Interface:** Android Views and XML layouts.
- **Data handling:** internal/local application data handling. The tested workflows do not rely on an external online server.
- **Password handling:** account creation uses the application's simple local password-hashing mechanism. This records the implemented project behaviour; it is not a cryptographic security audit or a claim of production-grade authentication security.
- **Testing approach:** manual functional checks of the main application workflows and grade-calculation examples.

## 3. Calculation rules and results

The module calculation depends on which evaluation components apply to the module:

| Evaluation structure | Weighting |
|---|---|
| TD + TP + Exam | TD 20% + TP 20% + Exam 60% |
| TD + Exam | TD 40% + Exam 60% |
| TP + Exam | TP 40% + Exam 60% |
| Exam only | Exam 100% |

A component that does not belong to a module's evaluation structure is excluded. If a component applies to the module but its grade is left empty, the missing grade is treated as **0**.

### 3.1 Module reference calculations

| Scenario | Calculation | Expected result | Reported result |
|---|---|---:|---|
| TD = 14, Exam = 12 | 14 × 0.40 + 12 × 0.60 | 12.8 | 12.8 — PASS |
| TP = 14, Exam = 12 | 14 × 0.40 + 12 × 0.60 | 12.8 | 12.8 — PASS |
| TD = 16, TP = 14, Exam = 11 | 16 × 0.20 + 14 × 0.20 + 11 × 0.60 | 12.6 | 12.6 — PASS |
| Exam = 15 only | 15 × 1.00 | 15.0 | 15.0 — PASS |
| TD = 14, applicable Exam left empty | 14 × 0.40 + 0 × 0.60 | 5.6 | 5.6 — PASS |

### 3.2 Algerian LMD teaching-unit calculations

For the two UE test examples, the average is weighted by the module coefficients:

`UE average = Σ(module average × module coefficient) ÷ Σ(module coefficients)`

**UE Fondamentale 1 (UEF1):** Analyse = 12.8 (coefficient 3), Algèbre = 14.2 (coefficient 2).

`(12.8 × 3 + 14.2 × 2) ÷ 5 = 13.36`

**Reported result:** 13.36 — **PASS**.

**UE Fondamentale 2 (UEF2):** Algorithmique = 12.6 (coefficient 3), Structure Machine = 12.4 (coefficient 2).

`(12.6 × 3 + 12.4 × 2) ÷ 5 = 12.52`

**Reported result:** 12.52 — **PASS**.

These examples use the UEF and module-coefficient structure shown in the Grades academic programme design. The earlier design mock-up's displayed Algorithmique average of 12.8 and UEF2 average of 12.64 do not match the current 20% / 20% / 60% rule. The testing documents therefore use the recalculated values, 12.6 and 12.52.

## 4. Passed tests

The following **35 tests are reported as PASS**, based on the project lead's manual verification:

| Test IDs | Area | Result |
|---|---|---|
| TC01–TC02 | Application launch and guest access | PASS |
| TC03–TC04 | Favourites and main navigation | PASS |
| TC05–TC07 | Programme, semester, and module consultation | PASS |
| TC08–TC11 | Grade entry, modification, individual deletion, and delete-all action | PASS |
| TC12–TC16 | Module calculation structures, including exam-only modules | PASS |
| TC17–TC18 | Algerian LMD UEF coefficient-weighted averages | PASS |
| TC19–TC21 | Instant, semester, and annual average display | PASS |
| TC22–TC27 | Missing-grade handling and grade validation | PASS |
| TC28–TC30 | Local data persistence, profile management, and separation of academic records | PASS |
| TC31–TC32 | Grade history and academic alerts | PASS |
| TC33–TC35 | Account creation, simple password hashing, authentication, and session handling | PASS |

## 5. Failed tests and known limitations

The following five tests are the only known failures in this test set:

| Test ID | Feature | Observed result | Status |
|---|---|---|---|
| TC36 | Enable notifications | Switching notifications ON does not activate notification behaviour. | **FAIL** |
| TC37 | Disable notifications | Switching notifications OFF does not control notification behaviour. | **FAIL** |
| TC38 | Light Mode | Selecting Light Mode does not change the interface appearance. | **FAIL** |
| TC39 | Dark Mode | Selecting Dark Mode does not change the interface appearance. | **FAIL** |
| TC40 | Language selection | Selecting another language does not update the interface text. | **FAIL** |

These settings are not functional in the current version. They are recorded as known limitations and possible future improvements.

## 6. Overall assessment

The manual test results indicate that the main Grades workflows operate as expected according to the project lead's checks. These include guest access, programme consultation, favourites, grade management, module and UE calculations, semester and annual averages, local data handling, profile and academic records, history, alerts, and account handling.

The calculation tests cover the evaluation structures used by the application: TD with Exam, TP with Exam, TD with TP and Exam, and Exam-only modules. An evaluation component that is not applicable to a module is excluded; an applicable component left empty is treated as zero.

The remaining known limitations are restricted to notification controls, appearance selection, and language switching. No external online server is required for the tested workflows. Account passwords are handled through the application's simple local hashing mechanism; this report does not constitute a security audit.

## 7. Final result

**35 / 40 tests passed (87.5%).**  
**5 / 40 tests failed (12.5%).**

The five failures correspond only to notification ON/OFF, Light Mode, Dark Mode, and language switching.
