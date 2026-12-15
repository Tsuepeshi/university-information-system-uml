@echo off
chcp 65001>nul
mode con: cols=140 lines=60
cd /d "%~dp0"
echo === Compiling Java sources ===
if not exist out mkdir out
javac -encoding UTF-8 -d out src\university\*.java
if errorlevel 1 goto error
echo Compilation OK (13 source files, 0 errors).
echo.
echo === Running demo scenario ===
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out university.Main --demo
if errorlevel 1 goto error
echo.
echo === Build and run completed successfully ===
goto end
:error
echo.
echo BUILD OR RUN ERROR.
:end
