# MMU Online Project Management System

A Java desktop coursework application for managing student project information and its related academic roles.

## Assignment and purpose

The assignment is to create an online-style project management system for a university setting. The submitted desktop implementation practices role-based workflows, form handling, and reading/writing structured records.

## What it contains

- Separate `original/` and `v1/` revisions of the application.
- Java Swing screens and controllers for account creation/sign-in, administrator and lecturer tasks, and student project views.
- Project records such as project name, assigned lecturer, and comments.
- CSV-backed account and project data in each version's `code/` folder.

## Technology

- Java (JDK required)
- Java Swing
- CSV files for local persistence

## Run

Choose `original/code/` or `v1/code/`, open the Java sources in an IDE, and run `realLogin` (the class with `main`). Keep that version's `users.csv` and `projects.csv` in the working directory so the application can load its sample data.
