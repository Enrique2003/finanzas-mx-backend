# Revisa las herramientas necesarias para Finanzas MX
# Uso: clic derecho > "Ejecutar con PowerShell", o en PowerShell:  .\verificar-entorno.ps1

function Probar($nombre, $comando) {
    Write-Host "`n=== $nombre ===" -ForegroundColor Cyan
    try { Invoke-Expression $comando 2>&1 | Select-Object -First 3 | ForEach-Object { Write-Host $_ } }
    catch { Write-Host "NO INSTALADO" -ForegroundColor Red }
}

Probar "Java (runtime)" "java -version"
Probar "Java (compilador)" "javac -version"
Write-Host "`n=== JAVA_HOME ===" -ForegroundColor Cyan
if ($env:JAVA_HOME) { Write-Host $env:JAVA_HOME } else { Write-Host "NO DEFINIDO" -ForegroundColor Yellow }
Write-Host "`n=== Ubicaciones de java ===" -ForegroundColor Cyan
Get-Command java -All -ErrorAction SilentlyContinue | ForEach-Object { Write-Host $_.Source }
Probar "Maven" "mvn -v"
Probar "Node.js" "node -v"
Probar "npm" "npm -v"
Probar "Angular CLI" "ng version"
Probar "Git" "git --version"
Probar "Docker" "docker --version"

Write-Host "`nCopia todo lo de arriba y pegalo en el chat." -ForegroundColor Green
Read-Host "Presiona Enter para cerrar"
