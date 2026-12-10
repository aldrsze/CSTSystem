#!/bin/sh
set -eu

cd "$(dirname "$0")"
mkdir -p out

javac -d out \
    src/cstsystem/CSTSystem.java \
    src/cstsystem/ConsoleUI.java \
    src/cstsystem/StaffManager.java \
    src/cstsystem/TicketManager.java \
    src/cstsystem/Ticket.java \
    src/cstsystem/User.java

exec java -cp out cstsystem.CSTSystem
