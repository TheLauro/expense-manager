# 💰 Expense Manager

*Read this in other language: [🇧🇷 Português](README.pt-br.md)*

A scalable financial expense tracking system built in Java, focused on architectural evolution and best practices.

## 📌 About the Project

This project started as an academic assignment with an open theme. I chose to develop an expense manager with one main goal: **to apply and consolidate the fundamentals of Object-Oriented Programming (OOP)** in practice.

More than just delivering a college assignment, the project's architecture was designed to allow the system to evolve in clear stages, scaling from a simple console base to a modern web application.

## 🚀 Current Version (v1.0.0)

The first release focuses on the application's core logic and file manipulation.

* **Interface:** Console Application (Terminal).
* **Data Storage:** Local persistence using JSON files.
* **Libraries:** **Gson** for serializing and deserializing Java objects.
* **Learning Focus:** Encapsulation, business rules, separation of concerns, and file I/O.

## 🗺️ Roadmap and Future Perspectives

The project is structured to evolve cumulatively. The documented next steps for future releases are:

- [x] **v1.0.0:** Console Application + JSON Persistence.
- [ ] **v2.0.0 (Next Goal):** Transformation into a complete **RESTful API**. File storage will be replaced by a Relational Database, using the **Spring Boot** ecosystem (Spring Web, Spring Data JPA, Hibernate).
- [ ] **v3.0.0:** Evolution into a **Full-Stack** application, building and integrating a Frontend to consume the API.

## 🛠️ How to Run the Current Version

1. Clone the repository.
2. Make sure you have the Java JDK installed.
3. Import the project into your preferred IDE and add the Gson dependency.
4. Run the main class to start the console menu.