param([switch]$NoBuild)
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
if (-not $NoBuild) { & "$PSScriptRoot\build.ps1" }
Set-Location $root
Write-Host "=== Java self-test ==="
java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp "$root\out" university.UniversitySelfTest
if ($LASTEXITCODE -ne 0) { throw "Java self-test failed" }
Write-Host "`n=== Model consistency check ==="
python "$root\tools\verify_model.py"
if ($LASTEXITCODE -ne 0) { throw "Model consistency check failed" }
