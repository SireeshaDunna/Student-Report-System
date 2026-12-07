$ErrorActionPreference = 'Stop'
Push-Location (Join-Path $PSScriptRoot 'StudentRepresentativeSystem')
$oldPassword = $env:SPRING_DATASOURCE_PASSWORD
$oldLocations = $env:SPRING_WEB_RESOURCES_STATICLOCATIONS
try {
    if (-not (Get-Command javac -ErrorAction SilentlyContinue)) {
        throw 'Install JDK 17 or 21 and add its bin directory to PATH.'
    }
    if (-not $env:SPRING_DATASOURCE_URL) {
        if (-not (Test-NetConnection localhost -Port 3306 -InformationLevel Quiet)) {
            throw 'Start MySQL on port 3306, or set SPRING_DATASOURCE_URL for your server.'
        }
    }
    $frontend = Join-Path $PSScriptRoot 'frontend'
    Push-Location $frontend
    try {
        if (-not (Get-Command npm.cmd -ErrorAction SilentlyContinue)) { throw 'Install Node.js 22.12 or newer.' }
        & npm.cmd ci
        if ($LASTEXITCODE -ne 0) { throw 'Frontend dependency installation failed.' }
        & npm.cmd run build
        if ($LASTEXITCODE -ne 0) { throw 'Frontend build failed.' }
        $dist = (Resolve-Path dist).Path + [IO.Path]::DirectorySeparatorChar
        $env:SPRING_WEB_RESOURCES_STATICLOCATIONS = ([Uri]$dist).AbsoluteUri
    } finally { Pop-Location }
    Write-Host 'After Spring Boot starts, open http://localhost:2069/index.html'
    if (-not $oldPassword) {
        $secret = Read-Host 'MySQL password' -AsSecureString
        $env:SPRING_DATASOURCE_PASSWORD = [System.Net.NetworkCredential]::new('', $secret).Password
    }
    & .\mvnw.cmd spring-boot:run
    $result = $LASTEXITCODE
} finally {
    $env:SPRING_WEB_RESOURCES_STATICLOCATIONS = $oldLocations
    $env:SPRING_DATASOURCE_PASSWORD = $oldPassword
    Pop-Location
}
exit $result
