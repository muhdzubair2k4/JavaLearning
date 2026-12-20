# JavaLearning

A structured Java learning workspace covering the language from first principles through object-oriented design, the collections framework, streams, file handling, multithreading and core data structures and algorithms. It ends with a small console **Bank Application** that brings several of these topics together.

All 75 Java source files compile with **JDK 25** (tested 20 December 2026) and use only the standard library.

## What is inside

### Java language and object-oriented design

| Package | Files | Topics |
|---|---:|---|
| `JavaLearning/Abstraction` | 5 | Abstract classes, interfaces and concrete implementations |
| `JavaLearning/ClassesAndObjects` | 5 | Classes, fields, methods, objects and encapsulation basics |
| `JavaLearning/Constructors` | 5 | Default, parameterised and overloaded constructors |
| `JavaLearning/Encapsulation` | 6 | Private state, getters/setters and access modifiers |
| `JavaLearning/Inheritance` | 5 | Inheritance, method overriding and `super` |
| `JavaLearning/Polymorphism` | 2 | Runtime polymorphism and dynamic dispatch |

### Core libraries and concurrency

| Package | Files | Topics |
|---|---:|---|
| `JavaLearning/CollectionFrameworks` | 4 | `ArrayList`, `LinkedList`, `Comparator` and a first look at streams |
| `JavaLearning/Stream` | 4 | Filtering, mapping, aggregation and salary/price analysis with the Stream API |
| `JavaLearning/FileHandling` | 12 | `File`, byte streams, character streams, buffered I/O, `Scanner`, copying and file metadata |
| `JavaLearning/Multithreading` | 5 | Extending `Thread`, `Runnable`, `sleep`, `join` and thread scheduling |

### Data structures and algorithms

| Package | Files | Topics |
|---|---:|---|
| `DSA/Searching` | 2 | Linear search and binary search |
| `DSA/Sorting` | 6 | Bubble, bidirectional bubble, exchange, insertion, selection and quick sort |
| `DSA/ExamPrep` | 2 | Stack and queue revision examples |
| `DSA/ExamAssig` | 5 | Queue-based exam questions and a linked-list queue |

### Bank Application

`BankApplication/` is a console application with:

- user creation and login (age 18+, password at least 7 characters with a digit or symbol);
- deposit, withdrawal and balance enquiry;
- custom checked exceptions for invalid age, weak passwords and insufficient funds;
- a `BankAccount` model and a `User` model.

Run it with:

```bash
java -cp out BankApplication.Models.SmartBankApp
```

The application stores users in memory only; data is lost when the process exits. It is a learning exercise, not a production banking system.

## Requirements

- JDK 17 or newer (tested with JDK 25).
- A terminal, or an IDE such as IntelliJ IDEA.

```bash
java -version
javac -version
```

## Compile everything

From the repository root:

```bash
# macOS / Linux
mkdir -p out
javac -d out $(find src -name "*.java")

# Windows PowerShell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out (Get-ChildItem src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName)
```

Compiled classes go to `out/`, which is ignored by Git.

## Run examples

Each class with a `main` method can be run independently. A few useful starting points:

```bash
java -cp out DSA.Sorting.BubbleSortAlgorithm
java -cp out DSA.Sorting.QuickSortAlgorithm
java -cp out DSA.Searching.BinarySearchAlgorithm
java -cp out JavaLearning.CollectionFrameworks.ArrayListExamp
java -cp out JavaLearning.Stream.QuestionSalarySummary
java -cp out JavaLearning.Multithreading.ExtendingThreadTest
java -cp out BankApplication.Models.SmartBankApp
```

Some file-handling examples read or write files relative to the working directory. Run them from a scratch folder if you do not want sample files created in the repository root.

## Repository structure

```text
JavaLearning/
├── src/
│   ├── BankApplication/
│   │   ├── Exceptions/         # custom checked exceptions
│   │   └── Models/             # User, BankAccount and console app
│   ├── DSA/
│   │   ├── ExamAssig/
│   │   ├── ExamPrep/
│   │   ├── Searching/
│   │   └── Sorting/
│   └── JavaLearning/
│       ├── Abstraction/
│       ├── ClassesAndObjects/
│       ├── CollectionFrameworks/
│       ├── Constructors/
│       ├── Encapsulation/
│       ├── FileHandling/
│       ├── Inheritance/
│       ├── Multithreading/
│       ├── Polymorphism/
│       └── Stream/
├── .gitignore
├── LICENSE
└── README.md
```

## Learning notes

- Most classes are deliberately small and print their results so the behaviour is easy to follow.
- The examples favour clarity over production concerns such as input validation at every boundary, persistence or concurrency safety.
- The Bank Application is an in-memory console demo. It does not connect to a database, payment network or real account.

## Licence

Released under the [MIT Licence](LICENSE) © 2026 Muhammad Zubair.

