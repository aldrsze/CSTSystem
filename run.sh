#!/bin/sh
set -eu

cd "$(dirname "$0")"
mkdir -p out

javac -d out \
    src/cstsystem/CSTSystem.java \
    src/cstsystem/Ticket.java \
    src/cstsystem/User.java

exec java -cp out cstsystem.CSTSystem
