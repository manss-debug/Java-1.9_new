$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$web = Join-Path $root 'src\main\webapp'
New-Item -ItemType Directory -Force (Join-Path $web 'css') | Out-Null
New-Item -ItemType Directory -Force (Join-Path $web 'js') | Out-Null
$files = @(
    @{ Url = 'https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css'; Path = (Join-Path $web 'css\bootstrap.min.css') },
    @{ Url = 'https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js'; Path = (Join-Path $web 'js\bootstrap.bundle.min.js') },
    @{ Url = 'https://code.jquery.com/jquery-3.6.4.min.js'; Path = (Join-Path $web 'js\jquery-3.6.4.min.js') }
)
foreach ($file in $files) {
    Write-Host "Downloading $($file.Url)"
    Invoke-WebRequest -Uri $file.Url -OutFile $file.Path
}
Write-Host 'Libraries downloaded successfully.' -ForegroundColor Green
