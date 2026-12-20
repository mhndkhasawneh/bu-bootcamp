# BU CS Foundations Bootcamp

My coursework for the Boston University Online AI Programs CS Foundations
Bootcamp. Each module gets its own folder, and every activity from here on
is submitted as a link to this repository.

## Structure

| Folder     | Topic                                              | Programs                                   |
|------------|----------------------------------------------------|--------------------------------------------|
| `module1/` | Development environment and first Java programs    | `HelloWorld.java`, `Greeting.java`         |
| `module2/` | Fundamentals: variables, control flow, methods, file I/O | `GradeAnalyzer.java` (reads `scores.txt`) |
| `module3/` | Data structures and object-oriented basics         | `Contact.java`, `ContactManager.java`      |
| `module4/` | Git and GitHub workflow                            | `notes.md`                                 |

## Running a program

All programs are plain Java (JDK 25) with no build tool. From a module folder:

```bash
javac *.java
java GradeAnalyzer
```

Compiled `.class` files are ignored by Git (see `.gitignore`).
