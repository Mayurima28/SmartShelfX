# Start the Spring Boot backend
Write-Host "Starting SmartShelfX Backend..." -ForegroundColor Green
Write-Host "Endpoint: http://localhost:8080" -ForegroundColor Cyan
Write-Host "API Login: POST http://localhost:8080/api/login" -ForegroundColor Cyan
Write-Host ""

java -jar target\SmartShelfX-0.0.1-SNAPSHOT.jar
