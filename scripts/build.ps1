param()
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
Set-Location $root
New-Item -ItemType Directory -Force -Path "$root\out" | Out-Null
$sources = Get-ChildItem "$root\src\university\*.java" | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d "$root\out" $sources
if ($LASTEXITCODE -ne 0) { throw "Ошибка компиляции" }
Write-Host "Compilation OK: $($sources.Count) source files, output: out\" -ForegroundColor Green
