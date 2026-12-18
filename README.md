# Student Report System - Java Basics

Practise Java: classes, methods, lists and input validation.

## Features
- Student class with name, rollNo and marks for 5 subjects
- Separate methods: calculateTotal, calculatePercentage, calculateGrade
- Formatted report table and class topper
- Search by roll number
- Text input does not crash, duplicate roll numbers rejected
- Grade boundaries: 90=A, 75=B, 60=C, 45=D, else F

## How to Compile and Run
```bash
javac Main.java
java Main
```

## Sample Output
```
Students count: 1
Name: Ravi
RollNo: 101
Mark 1: 90
Mark 2: 90
Mark 3: 90
Mark 4: 90
Mark 5: 90

--- Report ---
Ravi 101 450 90.0 A
Topper: Ravi
Search RollNo: 101
Found: Ravi A
```
## Checks Passed
- Typing `abc` for marks asks again, no crash
- Same rollNo twice shows "Duplicate! Try another."
- Exactly 90 gives Grade A
