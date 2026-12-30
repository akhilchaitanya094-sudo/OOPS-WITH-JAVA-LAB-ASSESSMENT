# Java Lab Experiment 2: JVM Trace & First OOP Program

Object-Oriented Programming with Java. Creates two `Student` objects and traces how the program is compiled and run by the JVM.

**Student:** Dumpati Harijeet, Section E

## Files
- `Student.java`: the program
- `run_student.py`: compiles and runs it from Python IDLE
- `output.png`: output screenshot

## How to run
Requires a JDK.

    javac Student.java
    java Student

Or open `run_student.py` in IDLE and press F5.

## Stack and heap
`number`, `s1` and `s2` are in the `main` stack frame. `s1` and `s2` are references to two separate `Student` objects on the heap.

## Output
![Output](output.png)
