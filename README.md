
<div align="center">

# 🐾 PawCare

### Happy paws, healthy lives.

A modern desktop application for simplifying pet clinic management.

![Java](https://img.shields.io/badge/Java-17+-355E48?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-789A82?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-Build-E3EDE4?style=flat-square&logo=apachemaven&logoColor=355E48)
![Status](https://img.shields.io/badge/Status-Completed-355E48?style=flat-square)

**Manage pets. Organize appointments. Make care simpler.**

</div>

---

## 🌿 About PawCare

PawCare is a desktop-based Pet Clinic Management System
designed to make managing pets, veterinarians and
appointments easier through a clean and intuitive interface.

Originally developed using Python and MySQL, PawCare
has been redeveloped using Java Swing and object
serialization as part of my Object-Oriented Programming
Lab course.

The application combines practical functionality with
a minimal, sage green interface.

## Features

| Module | Functionality |
| :--- | :--- |
| Dashboard | Live statistics, appointment overview and upcoming visits |
| Pet Management | Register, view, update and delete pet records |
| Veterinarian Management | Manage veterinarian information and specializations |
| Appointment Management | Schedule and manage clinic appointments |
| Smart Search | Live search, filtering and table sorting |
| Status Tracking | Color-coded appointment statuses |
| Pet Care Tips | Helpful pet care tips on the dashboard |
| Data Persistence | Permanent local storage using object serialization |

## Application Preview

### Dashboard

A central workspace displaying clinic statistics,
appointment summaries and pet care tips.

![Dashboard](docs/screenshots/dashboard.png)

### Pet Management

Register and manage pets through a simple form
with animal type selection and searchable records.

![Pet Management](docs/screenshots/pets.png)

### Veterinarian Management

Organize veterinarian information and specializations.

![Veterinarian Management](docs/screenshots/veterinarians.png)

### Appointment Management

Schedule visits using a date picker and manage
appointments with color-coded statuses.

![Appointment Management](docs/screenshots/appointments.png)

## Tech Stack

<div align="center">

![Java](https://img.shields.io/badge/Java-355E48?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-789A82?style=for-the-badge)
![FlatLaf](https://img.shields.io/badge/FlatLaf-355E48?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-789A82?style=for-the-badge&logo=apachemaven&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-355E48?style=for-the-badge&logo=intellijidea&logoColor=white)

</div>

| Technology | Purpose |
| :--- | :--- |
| Java | Core application development |
| Java Swing | Graphical user interface |
| FlatLaf | Modern look and feel |
| JCalendar | Interactive date picker |
| Object Serialization | Local data storage |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
PawCare/
├── src/main/java/com/pawcare/
│   ├── Main.java
│   ├── model/
│   │   ├── Pet.java
│   │   ├── Veterinarian.java
│   │   ├── Appointment.java
│   │   ├── AnimalType.java
│   │   └── AppointmentStatus.java
│   ├── storage/
│   │   └── FileStorage.java
│   ├── ui/
│   │   ├── MainFrame.java
│   │   ├── DashboardPanel.java
│   │   ├── PetPanel.java
│   │   ├── VeterinarianPanel.java
│   │   └── AppointmentPanel.java
│   └── util/
│       ├── Theme.java
│       ├── IconUtil.java
│       ├── CareTips.java
│       ├── TableFilter.java
│       └── StatusRenderer.java
├── docs/
├── pom.xml
└── README.md
```

## Data Storage

PawCare uses Java object serialization instead of
an external database.

Records are stored locally in three separate files:

- `pets.dat`
- `veterinarians.dat`
- `appointments.dat`

These files are generated automatically when needed.
Personal clinic records are excluded from the repository.

## OOP Concepts

The project demonstrates:

- Classes and objects
- Encapsulation
- Constructors
- Inheritance and polymorphism through Swing components
- Enumeration
- Object serialization
- Event handling
- Relationships between objects

## Getting Started

### Prerequisites

- JDK 17 or higher
- IntelliJ IDEA
- Maven

### Installation

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download the required dependencies.
4. Navigate to `src/main/java/com/pawcare/Main.java`.
5. Run the application.

No external database configuration is required.

## Project Documentation

The complete academic project report includes the
project description, ERD, UML class diagram,
implementation details and application screenshots.

[View Project Documentation](docs/PawCare_Final.pdf)

---

<div align="center">

**Made with care, for those who care.**

🐾

</div>
