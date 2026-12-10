# TEPSIT Exercise Repository

Collection of exercises completed during the T.E.P.S.I.T. (Tecnologia E Progettazone di Sistemi Informatici e di Telecomunicazioni) course, organized by language and topic. Each file contains clean, commented, and tested code.

## Repository Structure

| Directory       | Description                                              |
|-----------------|----------------------------------------------------------|
| Html            | HTML structure and semantic markup exercises             |
| Css             | CSS styling and layout exercises (Flexbox, Grid, Responsive) |
| JavaScript      | Interactive scripts, DOM manipulation, and front-end logic |
| Java            | Java exercises (classes, algorithms, data structures)    |
| C               | Programs in the C language                               |

## Languages and Technologies

- **Java**: Advanced level — classes, threads, synchronization, networking, algorithms
- **C**: Programs demonstrating pipe communication, process management
- **HTML/CSS/JavaScript**: Web development fundamentals and intermediate topics
- **Networking**: UDP/TCP socket programming, multi-threaded servers

## How to Run

### Java

```bash
# Compile
javac NomeFile.java

# Execute
java NomeClasse
```

### C

```bash
# Compile
gcc -o programma file.c

# Execute
./programma
```

### HTML + CSS + JavaScript

Open any `.html` file directly in a browser, or use VS Code with the "Live Server" extension for auto-reload.

## Organization of Files

Each exercise follows these conventions:

- Descriptive names in Italian or English
- Indented and readable code
- Explanatory comments when necessary
- Header with project description

Example structure:

```
Java/
├── Calcolatrice.java
├── GestioneFile.java
└── ...

Css/
├── 01_LayoutBasico.css
├── 02_Flexbox.css
└── ...
```

## Topics Covered

### Java Exercises

- **Threading**: Multi-threaded applications, synchronization, inter-thread communication
  - Botteghino del cinema (ticket booth with synchronized access)
  - Parcheggio (parking lot with mutex/lock)
  - Sistema di prenotazione posti (seat reservation system)
  - Indovina numero (number guessing game with server-client)
  - Server client UDP countdown (UDP datagram communication)
  - Server conta vocali e consonanti (TCP server counting vowels/consonants)
  - Thread synchronization examples (join, interrupt, synchronized blocks)

- **Networking**: Client-server applications
  - UDP protocol with message fragmentation handling
  - TCP socket communication with buffered I/O
  - Multi-threaded servers handling multiple clients

- **Concurrency**: Thread coordination, wait/notify patterns, race conditions

- **Classic exercises**: Fibonacci with memoization, ticket purchasing, parking lot management

### Web Exercises

- HTML structure and semantic tags
- CSS selectors, box model, Flexbox, and Grid layout
- JavaScript DOM manipulation and event listeners
- Form validation and interactive components
- Responsive design and media queries

## Requirements

- **Java**: JDK 11+ installed
- **C**: GCC or Clang compiler (MinGW on Windows)
- **HTML/CSS/JavaScript**: Modern browser (Chrome, Firefox, Edge, Safari)
- **IDE**: VS Code with extensions or IntelliJ IDEA

## Important Notes

- All files are written and tested on Linux/Windows
- Each exercise is independent and can be run singly
- Code comments are in Italian
- Some exercises are simplified for didactic clarity
- This repository serves as a personal archive of completed coursework

## License

This repository is distributed under the **MIT License**. You may freely use the code for educational and personal purposes.

## Author

**LuppoTalpa** | IIS F. Corni, Modena

For contact, see the GitHub profile.