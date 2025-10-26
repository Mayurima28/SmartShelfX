# Test the backend /api/login endpoint

Write-Host "Testing backend /api/login endpoint..." -ForegroundColor Green
Write-Host ""

# Test with sample credentials
$body = @{
    username = "test@example.com"
    password = "password123"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "http://localhost:8080/api/login" -Method Post -Body $body -ContentType "application/json"
    Write-Host "✓ Success! Received token:" -ForegroundColor Green
    Write-Host $response.token -ForegroundColor Yellow
} catch {
    Write-Host "✗ Error:" -ForegroundColor Red
    Write-Host $_.Exception.Message
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $responseBody = $reader.ReadToEnd()
        Write-Host "Response: $responseBody"
    }
}
