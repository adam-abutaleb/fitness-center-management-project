# Fitness Center Management System

A Java application to manage gym operations including member records, 
trainer profiles, ratings, and financial reporting for up to 100 users.

## Overview

Built as a semester-long project in Programming Fundamentals, earning 
100% across all submission phases. The system collects user input for 
trainers and members, processes it through dedicated classes, and 
outputs formatted reports including salary calculations, BMI 
classifications, activity levels, and trainer performance rankings.

## Features

- Add and manage up to 100 trainers and 100 members
- Trainer profiles: specialty, hourly rate, weekly hours, certification
- Member profiles: weight, height, weekly workout hours, phone number
- 2D ratings matrix: members rate each trainer on a 1–5 scale
- Per-trainer average rating calculation
- Trainers sorted highest to lowest by rating using bubble sort
- Overtime pay calculation (1.5x rate above 40 hours/week)
- Annual salary totals and 50-trainer budget projection
- BMI classification per member (Underweight / Healthy / Overweight / Obese)
- Activity level classification (Sedentary / Moderately Active / Highly Active)
- Trainer service quality rating and bonus eligibility (≥ 4.8 avg)
- Yoga trainer filter

## Project Structure

- `fitnessCenterManagementProject.java` — main driver, handles all I/O 
  and program flow
- `Trainer.java` — Trainer class with encapsulated data members, 
  getters/setters, and methods for salary, overtime, and service quality
- `Member.java` — Member class with encapsulated data members, 
  getters/setters, and methods for BMI and activity level

## How to Run

**Requirements:** Java JDK 8 or higher

```bash
javac fitnessCenterManagementProject.java Member.java Trainer.java
java fitnessCenterManagementProject
```

Follow the prompts to enter trainer and member information. All output 
is printed to the console.

## Technologies

- Java
- Object-Oriented Programming
- Multi-dimensional arrays
- Input validation

## Author

Adam Abutaleb  
Worcester State University — B.S. Computer Science & Mathematics  
[linkedin.com/in/adam-a-372943383](https://linkedin.com/in/adam-a-372943383)
