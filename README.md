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

The Java files are grouped under `src\cstsystem`: `CSTSystem` runs the menus,
`TicketManager` handles tickets, `StaffManager` handles accounts, `ConsoleUI`
contains shared console helpers, and `Ticket` and `User` hold the data.

On startup, create the administrator account. Staff can sign up from the login
menu, but an admin must approve each signup. Admins can create and assign
tickets, view/update/delete all waiting tickets, and manage staff accounts.
Staff management includes creating, viewing, updating, and deleting accounts;
admins can also approve staff signups and resolve the next ticket. Staff can
only view and resolve tickets assigned to their account. Deleting a staff
account reassigns its waiting tickets to the admin.
Enter `0` at an in-progress form prompt to abandon that action. Delete,
resolve, and approval actions proceed only after a `y` confirmation; enter `0`
or `n` to cancel. Invalid answers to `y/n` prompts ask again.

This is an in-memory demo: accounts and tickets reset when the program exits.
Passwords are stored as plain strings in memory, so do not use real credentials.
