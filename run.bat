@echo off
setlocal
cd /d "%~dp0"

if not exist "out" mkdir "out"

javac -d "out" "src\cstsystem\CSTSystem.java" "src\cstsystem\ConsoleUI.java" "src\cstsystem\StaffManager.java" "src\cstsystem\TicketManager.java" "src\cstsystem\Ticket.java" "src\cstsystem\User.java"
if errorlevel 1 exit /b %errorlevel%

java -cp "out" cstsystem.CSTSystem
exit /b %errorlevel%
