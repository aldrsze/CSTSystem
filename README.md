# Customer Service Ticketing System

A Java console app for creating, assigning, and resolving customer service tickets.

### Presentation
**Admin menu**
![Admin menu showing ticket and staff management options](screenshots/screenshot-2.jpg)

**Staff menu**
![Staff menu showing assigned-ticket actions](screenshots/screenshot-1.jpg)

### Technologies
- Java
- Java standard library (`Scanner`, `Queue`, and `LinkedList`)

### Features
- **Ticket queues**: VIP tickets are served before regular tickets; each queue is FIFO.
- **Ticket management**: Admins can create, view, update, and delete waiting tickets.
- **Staff accounts**: Admins can create and manage staff accounts and approve signups.
- **Role-based access**: Staff can only view and resolve tickets assigned to them.
- **Console prompts**: Enter `0` during supported forms to cancel. Invalid `y/n` answers prompt again.

### How I Built It
The project separates menu flow, console helpers, ticket management, staff management,
and data models into files under `src\cstsystem`. Tickets and accounts are stored in
memory and are cleared when the application exits.

### What I Learned
- **Queues**: VIP and regular work can be handled in FIFO order with separate queues.
- **Modular Java**: Related responsibilities can be separated into focused classes.

### Future Enhancements
- [ ] Save tickets and accounts between runs.
- [ ] Hash passwords before adding persistent account storage.

### How to Run the Project
1. Install a Java JDK that includes `javac`.
2. From the project folder, run `.\run.bat` on Windows or `sh ./run.sh` on Linux.
3. Create the initial admin account when prompted.

Both scripts compile the source files into `out` and start the application. No
external dependencies are required. Passwords are plain strings in memory; do
not use real credentials.

---
*Created by @aldrsze*
