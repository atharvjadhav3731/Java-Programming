# Java-Programming

## Project Overview

A structured collection of Core Java, Object-Oriented Programming (OOP), Collections Framework, Multithreading, Exception Handling, JDBC, Socket Networking, and AWT/Swing GUI programs.

This repository is organized into topic-wise directories following the Marvellous Infosystems GitHub portfolio guidelines (`01-Java-Fundamentals` through `14-JDBC`, including all 11 `12-Collections-Framework` subdivisions), plus `15-Networking` and `16-GUI-Programming` to retain the existing socket chat and desktop GUI modules. Every source file uses meaningful PascalCase naming and standardized header documentation.

## Features

- Topic-based modular organization across all 14 core Java curriculum directories plus `15-Networking` and `16-GUI-Programming`
- Full `12-Collections-Framework` subdivision covering `ArrayList`, `LinkedList`, `Vector`, `Stack`, `Queue`, `PriorityQueue`, `HashSet`, `TreeSet`, `HashMap`, `Hashtable`, and `TreeMap` with practical comparisons (e.g., `HashSet` vs. `TreeSet`, `HashMap` vs. `Hashtable` vs. `TreeMap`)
- Standardized source code documentation headers (file name, description, input, output, algorithm, time/space complexity, author)
- Clean separation of valid Java programs (116 files) and intentional compile-time constraint demonstrations (3 files)

## Technologies Used

- **Language:** Java (JDK 8+ / JDK 11+ compatible)
- **Compiler & Runtime:** `javac`, `java` (JVM)
- **Standard Packages:** `java.lang`, `java.util`, `java.io`, `java.net`, `java.sql`, `java.awt`, `javax.swing`
- **Database Driver (JDBC module):** MySQL Connector/J (`com.mysql.cj.jdbc.Driver`)
- **Build & Tooling:** Terminal / CLI, Git

## System Architecture

```text
Source File (*.java)
   │
   ▼  Compilation (Syntax, Type Checking, Package Resolution)
Java Compiler (javac)
   │
   ▼  Bytecode Generation (*.class)
Java Virtual Machine (JVM)
   │
   ▼  Execution (ClassLoader, Stack, Heap, Garbage Collector)
Standard Output / GUI / Network / Database Result
```

## Project Structure

```text
Java-Programming/
├── 01-Java-Fundamentals/          # Hello world, Scanner I/O, selection, loops, arrays & GC cleanup (19 files)
├── 02-Classes-and-Objects/        # Class encapsulation, Object methods (hashCode, finalize, toString, equals), Number & Student classes (10 files)
├── 03-Constructors/               # Default and parameterized constructors (2 files)
├── 04-Inheritance/                # Single-level inheritance and constructor chaining (1 file)
├── 05-Polymorphism/               # Upcasting dynamic dispatch and toString()/equals() overriding (6 files)
├── 06-Interfaces/                 # Interface contracts, Cloneable, constants, multiple interface implementation (7 files)
├── 07-Abstract-Classes/           # Abstract base class with concrete and abstract methods (1 file)
├── 08-Packages/                   # Custom Marvellous & Marvellous.Infosystem packages and import demo (4 files)
├── 09-Exception-Handling/         # try-catch-finally, multi-catch, throws propagation, custom AgeInvalid exception (8 files)
├── 10-Multithreading/             # Thread subclassing, Runnable, join(), thread naming, sleep() (9 files)
├── 11-File-Handling/              # Reserved placeholder (.gitkeep) for standalone file I/O programs
├── 12-Collections-Framework/      # 41 collection programs across 11 subdirectories:
│   ├── ArrayList/                 # Dynamic array lists, Iterator, Student objects (10 files)
│   ├── LinkedList/                # Doubly-linked list traversal and Student records (3 files)
│   ├── Vector/                    # Synchronized vectors and capacity growth (6 files)
│   ├── Stack/                     # LIFO stack push, pop, peek, search, empty (3 files)
│   ├── Queue/                     # FIFO Queue backed by LinkedList (1 file)
│   ├── PriorityQueue/             # Reserved placeholder (.gitkeep)
│   ├── HashSet/                   # Unordered unique sets (5 files)
│   ├── TreeSet/                   # Red-Black tree sorted sets (2 files)
│   ├── HashMap/                   # Key-value maps, keySet(), entrySet() (8 files)
│   ├── Hashtable/                 # Synchronized legacy hash table maps (2 files)
│   └── TreeMap/                   # Red-Black tree sorted key-value maps (1 file)
├── 13-Generics/                   # Reserved placeholder (.gitkeep) for custom generic classes/methods
├── 14-JDBC/                       # MySQL JDBC SELECT query demo (1 file)
├── 15-Networking/                 # TCP Socket chat client/server pairs (4 files)
├── 16-GUI-Programming/            # AWT Frame and Swing JFrame/JButton/ActionListener demos (6 files)
├── .gitignore
└── README.md
```

## Prerequisites

- Java Development Kit (`JDK 11` or newer recommended; `JDK 8+` supported)
- For `14-JDBC/JdbcSelectStudentsDemo.java`: MySQL server running on `localhost:3306` with database `PPA55` (`student` table) and `mysql-connector-j` JAR on the classpath

## Installation

1. Open the repository locally:
   ```bash
   cd Java-Programming
   ```
2. Verify your JDK installation:
   ```bash
   javac -version
   java -version
   ```

## Execution

Compile and run any standalone program into a temporary build folder so `.class` artifacts stay out of source directories:

```bash
javac -d /tmp/java-build 01-Java-Fundamentals/HelloWorld.java
java -cp /tmp/java-build HelloWorld
```

For multi-file packages (`08-Packages`), compile from inside `08-Packages/`:

```bash
cd 08-Packages
javac -d /tmp/java-pkg PackageImportDemo.java
java -cp /tmp/java-pkg PackageImportDemo
```

For `15-Networking`, start the server in one terminal and the client in another:

```bash
javac -d /tmp/java-net 15-Networking/SafeChatServerWithCleanup.java 15-Networking/SafeChatClientWithCleanup.java
java -cp /tmp/java-net SafeChatServerWithCleanup
# In a second terminal:
java -cp /tmp/java-net SafeChatClientWithCleanup
```

## Sample Input and Output

### 1. `01-Java-Fundamentals/HelloWorld.java`

**Output:**
```text
Jay Ganesh..
```

### 2. `04-Inheritance/SingleLevelInheritanceDemo.java`

**Output:**
```text
Inside Base Constructor
Inside Derived Constructor
Inside Base fun
Inside Base gun
Inside Derived sun
```

### 3. `07-Abstract-Classes/AbstractClassDemo.java`

**Output:**
```text
Addition is : 21
Substraction is : 1
Multiplication is : 110
```

### 4. `12-Collections-Framework/TreeSet/TreeSetSortedStringsDemo.java`

**Output:**
```text
[Amit, Bhushan, Chetan, Dipak, Gaurav]
```

## Technical Concepts Implemented

- **Java Fundamentals & Arrays:** `Scanner` input, `if-else` selection, `for`/`while` iteration, fixed and dynamic `new int[]` arrays, `.length`, and `System.gc()` hints
- **Object-Oriented Programming:** Encapsulation, default & parameterized constructors, single-level inheritance, runtime polymorphism via upcasting, abstract classes, and interfaces (`Cloneable`, multiple interface implementation)
- **`java.lang.Object` Contract:** `toString()`, `equals()`, `hashCode()`, `getClass()`, `clone()`, and `finalize()`
- **Packages & Exception Handling:** Multi-level custom packages (`Marvellous`, `Marvellous.Infosystem`), `try-catch-finally`, `throws`, and custom checked exceptions (`AgeInvalid`)
- **Multithreading:** Extending `Thread`, implementing `Runnable`, `join()`, `setName()`, and `Thread.sleep()`
- **Collections Framework:** Practical examples and behavioral comparisons across `List`, `Queue`, `Set`, and `Map` implementations
- **JDBC, Networking & GUI:** MySQL connectivity via `DriverManager`/`ResultSet`, TCP `Socket`/`ServerSocket` chat I/O, and AWT/Swing event-driven interfaces

## Testing

- **Static Verification Performed:** All 119 `.java` files were checked structurally via script for matching class-to-filename declarations, standardized documentation headers, valid package paths, and balanced braces/delimiters.
- **Bytecode Compilation Note:** `javac` runtime is not installed in the local environment (`Unable to locate a Java Runtime`), so live `javac`/`java` execution was not run during organization.
- **Intentional Compile-Time Error Demonstrations (3 / 119):**
  - `01-Java-Fundamentals/ArrayDeclarationSyntaxError.java` (`int Arr[5] = {0};` invalid C-style array syntax in Java)
  - `06-Interfaces/InterfaceUnimplementedError.java` (`Hello` implements `Demo` without defining `fun()`)
  - `10-Multithreading/RunnableStartCompileError.java` (invoking `.start()` directly on a `Runnable` instance)

## Challenges and Learnings

- **Recovered Broken & Error-Prone Files:** Replaced empty 0-byte `VirtualDemo.java` and fixed `VirtualDemo6.java` (extra brace in `bun()`) from `recovery/java/VirtualDemo6.java`; replaced lowercase `abstractdemo.java` with PascalCase `AbstractClassDemo.java` (removing stray `};`); fixed `GUI2.java` class typo (`GUIa`), `GUI1..6` window title typo (`Mervellous PPA`), `DemoEquals*` message typos, and `program439.java` mismatched class name (`program438`).
- **Removed Credentials & Build Artifacts:** Replaced the hardcoded database password in `MarvellousJDBC.java` using the clean `recovery/java/MarvellousJDBC.java` version, and removed stale `Addition.class` from the root directory.
- **Organized Custom Packages:** Moved `PPA.java`, `LB.java`, and `Python.java` into `08-Packages/Marvellous/` and `08-Packages/Marvellous/Infosystem/` so `javac` resolves imports cleanly.
- **Integrated Unique Recovery Programs:** Added array fundamentals (`program337`–`program346`), OOP `Number` array encapsulation (`program356`–`program357`), all 6 interface demos (`InterfaceDemo*.java`), and the full Collections Framework suite (`program406`–`program450`).

## Limitations

- Folders `11-File-Handling`, `12-Collections-Framework/PriorityQueue`, and `13-Generics` currently contain `.gitkeep` placeholders awaiting dedicated examples.
- `14-JDBC/JdbcSelectStudentsDemo.java` requires a local MySQL instance (`PPA55` database) and `mysql-connector-j` driver at runtime, and uses an empty password placeholder (`""`) that must be configured locally before execution.
- `10-Multithreading/ThreadSleepWithJoin.java` uses `Thread.sleep(100000)` per loop iteration as originally written.

## Future Enhancements

- Add standalone file I/O programs (`FileInputStream`, `FileOutputStream`, `BufferedWriter`, `Files`) under `11-File-Handling`
- Add `PriorityQueue` examples under `12-Collections-Framework/PriorityQueue`
- Add custom generic class and method examples under `13-Generics`
- Compile and execute all 116 valid `.java` files once a JDK is installed locally

## Author

- **Name:** Atharav Jadhav
- **GitHub:** `@atharvjadhav3731`

## Acknowledgements

- Guided by the Pre-Placement Activity (PPA) & Logic Building curriculum guidelines from Marvellous Infosystems.
