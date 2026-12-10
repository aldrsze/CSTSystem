# CSTSystem

A console-based customer service ticketing system written in Java.

Run the build-and-start script for your operating system:

```powershell
.\run.bat
```

```sh
sh ./run.sh
```

Both scripts compile the Java files into `out` and start the application.
Interactive terminals clear between menus and use Unicode headers. Results
pause until Enter is pressed; redirected input uses plain-text headers.

The Java files are grouped under `src\cstsystem`; `CSTSystem` contains the
program flow, while `Ticket` and `User` hold their related data.

On startup, create the administrator account. Staff can sign up from the login
menu, but an admin must approve each signup. Admins can create and assign
tickets, view and resolve all tickets, approve staff, and view users. Staff can
only view and resolve tickets assigned to their account.

This is an in-memory demo: accounts and tickets reset when the program exits.
Passwords are stored as plain strings in memory, so do not use real credentials.
