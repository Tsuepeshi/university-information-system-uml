@echo off
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0render-diagrams.ps1" %*
