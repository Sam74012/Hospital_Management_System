@echo off
setlocal

where javac >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: javac is required. >&2
    exit /b 1
)

where java >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: java is required. >&2
    exit /b 1
)

for %%I in (.) do set "current_dir=%%~nxI"
if /I "%current_dir%"=="src" (
    cd ..
)

if not exist out mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
set "compile_status=%errorlevel%"
del sources.txt

if %compile_status% neq 0 (
    echo Compilation failed.
    pause
    exit /b %compile_status%
)

java -cp out hospital.Main