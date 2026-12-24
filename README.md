
# PawCare

*Happy paws, healthy lives.*

PawCare is a Java desktop application for pet clinics. Staff can register pets, look up veterinarians and schedule visits. The dashboard shows today's workload and upcoming appointments at a glance.

![PawCare dashboard showing visit counts and upcoming appointments](docs/screenshots/dashboard.png)

## What's included

| Module | What you can do |
| --- | --- |
| Dashboard | Review today's visits, check appointment status and open the most common tasks. |
| Pet Management | Register pets, update owner details, search by pet or owner and filter by animal type. |
| Veterinarian Management | Maintain contact details and find veterinarians by name or specialization. |
| Appointment Management | Choose a pet, veterinarian and date, record the reason for the visit and track scheduled, completed or cancelled appointments. |

## Application preview

### Pet Management

![Pet registration form and searchable list of registered pets](docs/screenshots/pets.png)

### Veterinarian Management

![Veterinarian directory with specializations and contact details](docs/screenshots/veterinarians.png)

### Appointment Management

![Appointment form and visit history filtered by status](docs/screenshots/appointments.png)

## Run the project

Install IntelliJ IDEA, Git and JDK 17. IntelliJ IDEA's bundled Maven is sufficient.

1. In IntelliJ IDEA, choose **Get from Version Control** or **Clone Repository**.
2. Enter `https://github.com/thasf1ya/PawCare.git` and select **Clone**.
3. Open the project as a Maven project and let IntelliJ IDEA load the dependencies from `pom.xml`.
4. Under **File → Project Structure → Project**, set the project SDK to JDK 17.
5. Open `src/main/java/com/pawcare/Main.java` and run `Main.main()`. Use the project root as the working directory.

## Built with

- Java 17 and Swing for the desktop application
- FlatLaf 3.6.2 for the interface theme
- JCalendar 1.4 for date selection
- Maven for dependency management and builds

## Project structure

The Java packages live under `src/main/java/com/pawcare/`.

| File or directory | Purpose |
| --- | --- |
| `Main.java` | Starts the application. |
| `model/` | Defines pets, veterinarians, appointments, animal types and appointment statuses. |
| `ui/` | Contains the main window, dashboard and management panels. |
| `storage/FileStorage.java` | Reads and writes local records. |
| `util/` | Provides shared filters, table renderers, icons, theme settings and care tips. |
| `pom.xml` | Sets the Java version and dependencies at the project root. |
| `docs/` | Holds the documentation and screenshots at the project root. |

## Data storage

PawCare uses Java object serialization to save each list of records as a binary file. When the application loads a list, it reads the objects back into memory. If a file is missing, PawCare creates it with an empty list.

- `data/pets.dat` stores pet profiles and owner contact details.
- `data/veterinarians.dat` stores veterinarian profiles and specializations.
- `data/appointments.dat` stores visit details and links each appointment to a pet and veterinarian by ID.

Git ignores the `data/` directory and all `.dat` files. A fresh clone starts with no clinic records.

## OOP implementation

- **Encapsulation** keeps record fields private. The application accesses them through methods on each model.
- **Abstraction** lets the panels call `FileStorage.save()` and `FileStorage.load()` without handling file streams themselves.
- **Inheritance** lets each management panel extend Swing's `JPanel` and the main window extend `JFrame`.
- **Polymorphism** lets Swing use the custom `StatusRenderer` to display appointment statuses through its standard table renderer interface.

## Project documentation

[Read the full PawCare project documentation (PDF)](docs/PawCare_Documentation.pdf)

*Made with care, for those who care.*
