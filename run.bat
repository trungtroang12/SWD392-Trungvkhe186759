@echo off
if not exist build\classes mkdir build\classes

javac -encoding UTF-8 -d build\classes src\app\*.java src\controller\*.java src\model\*.java src\repository\*.java src\service\*.java src\view\*.java

if errorlevel 1 (
    echo.
    echo Bien dich that bai!
    pause
    exit /b 1
)

java -cp build\classes app.Main
pause