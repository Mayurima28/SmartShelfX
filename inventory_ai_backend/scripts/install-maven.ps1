<#
install-maven.ps1
Usage (Admin PowerShell recommended):
    .\install-maven.ps1
This script will try to install Maven via Chocolatey if available, otherwise it will download Apache Maven 3.9.5
and install it to C:\apache-maven and update the PATH for new terminals.
#>

$ErrorActionPreference = 'Stop'
Write-Host "Starting Maven install script..."

function Install-WithChocolatey {
    Write-Host "Chocolatey detected. Installing Maven via choco..."
    choco install maven -y
}

function Install-Manual {
    $version = '3.9.5'
    $file = "apache-maven-$version-bin.zip"
    $out = Join-Path $env:USERPROFILE "Downloads\$file"
    # Use the Apache archive URL which is stable
    $url = "https://archive.apache.org/dist/maven/maven-3/$version/binaries/$file"
    Write-Host "Downloading Maven $version from $url to $out"
    Invoke-WebRequest -Uri $url -OutFile $out

    $destRoot = 'C:\apache-maven'
    Write-Host "Extracting to $destRoot"
    if (-Not (Test-Path $destRoot)) { New-Item -ItemType Directory -Path $destRoot | Out-Null }
    Expand-Archive -Path $out -DestinationPath $destRoot -Force

    $mvnbin = Join-Path $destRoot "apache-maven-$version\bin"
    Write-Host "Adding $mvnbin to PATH (for current session and persisted for future sessions)"
    $env:PATH = "$mvnbin;" + $env:PATH
    # Persist for new sessions
    setx PATH "$mvnbin;$env:PATH" | Out-Null

    Write-Host "Maven installed to $mvnbin"
}

try {
    # Check for choco
    $choco = Get-Command choco -ErrorAction SilentlyContinue
    if ($choco) {
        Install-WithChocolatey
    } else {
        Write-Host "Chocolatey not found, performing manual install (requires internet)."
        Install-Manual
    }

    Write-Host "Verifying mvn..."
    $mvn = Get-Command mvn -ErrorAction SilentlyContinue
    if (-not $mvn) {
        Write-Host "mvn command still not found in this session. Please close and reopen your PowerShell terminal and run 'mvn -v' to verify."
    } else {
        & mvn -v
    }

    Write-Host "Done. If mvn is available, run the project with: mvn -DskipTests -Dspring-boot.run.profiles=dev spring-boot:run"
} catch {
    Write-Error "Installation failed: $_"
    throw
}
