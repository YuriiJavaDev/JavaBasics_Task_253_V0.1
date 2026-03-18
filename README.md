# Student Records: Dynamic Age Management (JavaBasics_Task_253_V0.1)

## 📖 Description
In educational management systems, student data like age must be both initialized and periodically updated. This project demonstrates the complete **Encapsulation Cycle**. By using a private field `studentAge`, we prevent direct external tampering. Access is strictly mediated through a **Parameterized Constructor** for birth-state, a **Getter** for reading, and a **Setter** for updates. This ensures the object remains the "single source of truth" for its own data.

## 📋 Requirements Compliance
- **Encapsulation**: Used the `private` modifier for the `studentAge` field.
- **Initialization**: Provided a public constructor to set the starting age.
- **State Modification**: Implemented `setStudentAge(int newAge)` for data updates.
- **Data Retrieval**: Implemented `getStudentAge()` for secure reading.

## 🚀 Architectural Stack
- Java 8+ (Object-Oriented Programming, Access Modifiers, State Management)

## 🏗️ Implementation Details
The flow follows standard Java Bean conventions:
**Creation**: Object is born with an initial value via the constructor.
**Update**: The external `Solution` class requests a change through the setter.
**Verification**: The new state is confirmed via the getter.

## 📋 Expected result
```text
New age: 20
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_253/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                  ├── StudentProfile.java
    │                  └── Solution.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class Solution {

    public static void main(String[] args) {

        StudentProfile profile = new StudentProfile(18);

        profile.setStudentAge(20);

        System.out.println("New age: " + profile.getStudentAge());
    }
}
```
```java
package com.yurii.pavlenko;

public class StudentProfile {
    private int studentAge;

    public StudentProfile(int age) {
        this.studentAge = age;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int newAge) {
        this.studentAge = newAge;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
