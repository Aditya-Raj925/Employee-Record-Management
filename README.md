# Employee Record Management System

A console-based Java application demonstrating CRUD operations on employee
records using the **Java Collections Framework** (`List`, `Set`, `Map`).

## How to Compile & Run

```bash
javac *.java
java Main
```

## Files

| File                  | Purpose                                              |
|------------------------|-------------------------------------------------------|
| `Employee.java`        | Data model for one employee record                   |
| `EmployeeManager.java` | Core CRUD logic + collection-based indexing           |
| `Main.java`            | Console menu / user interaction layer                 |

## Why each Collection type was chosen

| Collection                                   | Used for                                  | Why                                                                 |
|-----------------------------------------------|--------------------------------------------|----------------------------------------------------------------------|
| `HashMap<Integer, Employee>`                  | Primary store, keyed by employee ID        | O(1) add, update, delete, and lookup by ID — the most frequent operation |
| `HashSet<String>`                             | Registry of emails already in use          | O(1) duplicate-email detection when adding/updating a record         |
| `TreeMap<String, List<Employee>>`             | Employees grouped by department            | O(1)-ish department lookup, and department names come back **automatically sorted alphabetically** — no manual sort needed |
| `ArrayList<Employee>`                         | Temporary list whenever a *sorted* view of all employees is needed (by name, salary, or ID) | Lists support `Collections.sort()` / `List.sort()` with custom `Comparator`s, which `Map`/`Set` don't allow directly |

This combination means:
- **Single-record operations** (add/update/delete/find by ID) are all **O(1)** thanks to the `HashMap`.
- **Uniqueness constraints** (no duplicate email) are enforced in **O(1)** via the `HashSet`.
- **Group queries** (e.g. "show me everyone in Engineering") are **O(1)** to locate the bucket via the `TreeMap`, with departments naturally kept in sorted order.
- **Ordered/report-style views** (sort by salary, sort by name) are produced on demand using `ArrayList` + `Comparator`, without disturbing the underlying indexes.

## Features

- Add employee (rejects duplicate ID or duplicate email)
- Update employee (partial updates — leave a field blank to keep it unchanged)
- Delete employee
- Search by ID (O(1))
- Search by Department (O(1))
- Search by Name (keyword, case-insensitive)
- View all employees sorted by ID / Name / Salary
- Department headcount summary
- Aggregate statistics (total employees, average salary)

## Sample Data

The app preloads 5 sample employees on startup so you can explore the menu
immediately without manual data entry.

## Possible Extensions

- Persist data to a file or database (currently in-memory only)
- Add a `LinkedHashMap` if insertion-order display is desired instead of ID order
- Add salary-range search using a `TreeMap<Double, List<Employee>>`
- Wrap exceptions from malformed input more gracefully with custom exception classes
