# run-dev.ps1
# Usage: .\run-dev.ps1
# Starts the Spring Boot application with the 'dev' profile (H2 in-memory DB)

param()

Set-Location -Path (Split-Path -Path $MyInvocation.MyCommand.Definition -Parent)
Set-Location -Path ..

if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
    Write-Host "mvn not found. Run scripts\install-maven.ps1 first or install Maven manually."
    exit 1
}

Write-Host "Starting Spring Boot (dev profile) ..."
mvn -DskipTests -Dspring-boot.run.profiles=dev spring-boot:run
