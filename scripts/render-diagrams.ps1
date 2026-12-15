param([string]$PlantUmlJar = "")
$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
Set-Location $root
if (-not $PlantUmlJar) { $PlantUmlJar = Join-Path $root "tools\plantuml.jar" }
if (-not (Test-Path $PlantUmlJar)) {
    Write-Host "PlantUML JAR не найден, скачиваю..."
    New-Item -ItemType Directory -Force -Path (Split-Path $PlantUmlJar) | Out-Null
    Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/net/sourceforge/plantuml/plantuml/1.2024.7/plantuml-1.2024.7.jar" -OutFile $PlantUmlJar -TimeoutSec 180
}
$models = Get-ChildItem "$root\models\*.puml" | ForEach-Object { $_.FullName }
java -jar $PlantUmlJar -charset UTF-8 -tpng -o "$root\diagrams" $models
if ($LASTEXITCODE -ne 0) { throw "Ошибка рендера PNG" }
java -jar $PlantUmlJar -charset UTF-8 -tsvg -o "$root\diagrams" $models
if ($LASTEXITCODE -ne 0) { throw "Ошибка рендера SVG" }
Write-Host "Диаграммы обновлены: $((Get-ChildItem "$root\diagrams").Count) файлов в diagrams\" -ForegroundColor Green
