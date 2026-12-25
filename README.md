# Data Structures Assignments

This repository contains my Data Structures course assignments implemented in **Java**.

## Student Information
- **Name & Group:** Mohammed Saad Yousef Al-Dhaifi - CyberSecurity - G3
- **Course:** Data Structures
- **Environment:** Java (JDK 21; compatible with JDK 8+)
- **GitHub Repository:** https://github.com/m-s-aldhaifi/Assignments

## Repository Structure
```text
Assignments/
├── README.md
├── .gitignore
├── docs/
│   └── ds_assignment_1_theory.pdf
└── src/
    └── assignment_1/
        ├── ArrayTasks.java
        ├── SinglyLinkedListTasks.java
        ├── DoublyLinkedListTasks.java
        └── CircularLinkedListTasks.java
```

## Assignment 1 (`assignment_1`)
- **Deadline:** 10th Week
- **Theoretical Question:** Comparison between Singly, Circular, and Doubly Linked Lists (uses, pros, cons, and time complexity reference) — see `docs/ds_assignment_1_theory.pdf` (printed and submitted separately).
- **Lab Questions (All 16 Questions Implemented):**

| File | Questions | Covered Operations |
| :--- | :---: | :--- |
| `src/assignment_1/ArrayTasks.java` | Q1 – Q4 | Clone an array, remove a random element, remove a specific element, reverse an array in-place |
| `src/assignment_1/SinglyLinkedListTasks.java` | Q5 – Q9 | Concatenate two lists, rotate right by `k`, search position (1-based), find index (0-based), remove at position (0-based) |
| `src/assignment_1/DoublyLinkedListTasks.java` | Q10 – Q12 | Remove duplicates, reverse traversal print, search element (0-based) |
| `src/assignment_1/CircularLinkedListTasks.java` | Q13 – Q16 | Insert at position (0-based), delete at position (0-based), search element (0-based), split into two halves |

Each question is clearly labeled with comments inside the source files, and every class includes a `main` method with sample test cases.

## How to Compile & Run

### From Terminal (inside `Assignments/`)
```bash
javac -d out src/assignment_1/*.java
java -cp out assignment_1.ArrayTasks
java -cp out assignment_1.SinglyLinkedListTasks
java -cp out assignment_1.DoublyLinkedListTasks
java -cp out assignment_1.CircularLinkedListTasks
```

### From IntelliJ IDEA
1. Open the `Assignments` folder as a project (with **JDK 21**).
2. Expand `src/assignment_1/`.
3. Run the `main` method in any of the four classes directly.