@echo off
echo ==========================================
echo Compilando producto-service
echo ==========================================
call mvnw.cmd clean package -DskipTests
echo.
echo Compilacion completada.