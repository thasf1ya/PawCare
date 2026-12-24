<div align="center">

# 🌿 PawCare 2.0

A desktop workspace for pet clinics

![Java 17](https://img.shields.io/badge/Java-17-355E48?style=flat-square) ![Swing](https://img.shields.io/badge/UI-Swing-789A82?style=flat-square) ![Maven](https://img.shields.io/badge/Build-Maven-E3EDE4?style=flat-square)

</div>

## Project Documentation

[View the PawCare 2.0 project documentation (PDF)](docs/PawCare_Documentation.pdf)

## A day at the clinic

- **Overview** — Check upcoming visits, appointment counts and pet care tips.
- **Pets** — Register pets, update owner details and filter by animal type.
- **Veterinarians** — Search the directory by name or specialization.
- **Appointments** — Pair a pet with a veterinarian, choose a date and track scheduled, completed or cancelled visits.

## Run locally

Install JDK 17 and Maven. From the project root, run

```sh
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=com.pawcare.Main
```

In IntelliJ IDEA, open `pom.xml` as a Maven project, select JDK 17 and run `com.pawcare.Main` with the project root as the working directory.

## Inside PawCare

Java Swing and FlatLaf 3.6.2 provide the sage and cream interface. JCalendar 1.4 handles date selection. Java serialization keeps records on the local machine.

```text
docs/                       Project documentation
pom.xml                     Maven dependencies and Java settings
src/main/java/com/pawcare/
  Main.java                 Application entry point
  model/                    Pets, veterinarians and appointments
  storage/                  Local file persistence
  ui/                       Main window, dashboard and forms
  util/                     Theme, icons, filters and care tips
```

Keep the local `data/` directory private. Git ignores it and all `.dat` files. A fresh clone starts without clinic records.
