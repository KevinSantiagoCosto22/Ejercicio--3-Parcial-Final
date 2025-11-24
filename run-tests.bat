@echo off
setlocal

REM Crear bin si no existe
if not exist bin mkdir bin

REM Comprobar existencia del JAR de JUnit
if not exist "lib\junit-platform-console-standalone-1.10.0.jar" (
  echo Error: no se encontro lib\junit-platform-console-standalone-1.10.0.jar en la carpeta lib.
  echo Descarga el JAR o ajusta la ruta en este script.
  pause
  exit /b 1
)

echo ===================================
echo Buscando archivos .java (recursivo)...
echo ===================================
if exist sources.txt del /f /q sources.txt
for /r %%f in (*.java) do @echo %%f>>sources.txt

if not exist sources.txt (
  echo No se encontraron archivos .java en este directorio ni subdirectorios.
  pause
  exit /b 1
)

echo.
echo ===================================
echo Compilando todos los .java en bin...
echo ===================================
javac -cp "lib\junit-platform-console-standalone-1.10.0.jar" -d bin @sources.txt
if errorlevel 1 (
  echo La compilacion fallo. Revisa errores arriba.
  pause
  exit /b 1
)

echo.
echo ===================================
echo Ejecutando pruebas (JUnit)...
echo ===================================
java -jar lib\junit-platform-console-standalone-1.10.0.jar --class-path bin --scan-class-path

pause
endlocal