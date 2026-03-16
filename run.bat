@echo off
rem Auto-compile and run Java project Lab4, output classes to "out" folder

cd /d "%~dp0"

rem Create output directory if it does not exist
if not exist out (
    mkdir out
)

echo Compiling...
javac -cp src -d out src\Product.java src\ProductArray.java src\Main.java
if errorlevel 1 (
    echo.
    echo Compilation error. Please check your code.
    pause
    exit /b
)

echo.
echo Running program...
java -cp out src.Main

echo.
pause

