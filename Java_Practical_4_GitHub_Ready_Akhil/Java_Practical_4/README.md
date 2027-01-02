# Java Practical 4 — Runtime Polymorphism

**Subject:** AM25417406 — Object-Oriented Programming with Java  
**Practical:** Shape superclass with Circle, Rectangle and Triangle subclasses  
**Student:** A. Manoj  
**Branch / Section:** CSE (AI-ML) – E  
**GitHub repository:** https://github.com/akkuradamanoj944-sketch/Java-Lab-practical.git

## Aim
Create a `Shape` superclass and three subclasses that override `area()` and `toString()`. Process the objects through a `Shape[]` array to demonstrate runtime polymorphism.

## Project structure
```text
Java_Practical_4/
├── src/
│   ├── Shape.java
│   ├── Circle.java
│   ├── Rectangle.java
│   ├── Triangle.java
│   └── ShapeDemo.java
├── screenshots/
│   └── actual_execution_output.webp
├── college_header.png
└── README.md
```

## Compile and run
Open a terminal in this project folder and execute:

```powershell
javac -d out src\*.java
java -cp out ShapeDemo
```

## Expected/observed output
The supplied terminal screenshot shows successful compilation and execution:
- Circle radius = 5.0; area = 78.53981633974483
- Rectangle dimensions = 10.0 × 4.0; area = 40.0
- Triangle base = 8.0, height = 6.0; area = 24.0

## Concept demonstrated
`Shape[]` stores references to different subclass objects. The call to `s.area()` is dynamically dispatched to the implementation belonging to the object's actual runtime class. The overridden `toString()` similarly prints the appropriate shape description.

## Evidence
`screenshots/actual_execution_output.webp` is the terminal screenshot supplied after running the program in VS Code.
