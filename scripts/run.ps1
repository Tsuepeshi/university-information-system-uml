param([switch]$Interactive, [switch]$NoBuild)
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
if (-not $NoBuild) { & "$PSScriptRoot\build.ps1" }
Set-Location $root
if ($Interactive) {
    java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp "$root\out" university.Main
} else {
    java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" -cp "$root\out" university.Main --demo
}
