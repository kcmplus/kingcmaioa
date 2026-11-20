# Build customer delivery package WITH KCG business source
# (kingcmaioa-example + kcg-* packs + frontend views/api/kcg).
# Strips private keys and vendor Maven publish credentials only.
# Usage (repo root): powershell -File tools\license\package-customer.ps1
$ErrorActionPreference = "Stop"
$root = Resolve-Path (Join-Path $PSScriptRoot "..\..")
$dest = Join-Path $root "dist\customer-src"
if (Test-Path $dest) { Remove-Item $dest -Recurse -Force }
New-Item -ItemType Directory -Force -Path $dest | Out-Null

robocopy $root $dest /E /NFL /NDL /NJH /NJS /nc /ns /np `
  /XD target node_modules dist .git .idea .vscode .claude .cursor .tmp_ocr_crops demo deploy-jar `
  /XF *.log kingcmaioa-license-private.key kingcmaioa-license-private.key.pub

# Do not ship private keys / license tooling
Remove-Item (Join-Path $dest "tools\license\*.key") -Force -ErrorAction SilentlyContinue
Remove-Item (Join-Path $dest "tools\license\*.pub") -Force -ErrorAction SilentlyContinue
Remove-Item (Join-Path $dest "tools\license\LicenseTool.java") -Force -ErrorAction SilentlyContinue
Remove-Item (Join-Path $dest "tools\license\LicenseTool.class") -Force -ErrorAction SilentlyContinue

# Ensure customer builds example (KCG backend) from source
$vendorMarker = Join-Path $dest "backend\kingcmaioa-java-boot\kingcmaioa-example\.vendor-source"
if (-not (Test-Path $vendorMarker)) {
  New-Item -ItemType File -Path $vendorMarker -Force | Out-Null
}

$exampleJava = @(Get-ChildItem (Join-Path $dest "backend\kingcmaioa-java-boot\kingcmaioa-example") -Recurse -Filter *.java -ErrorAction SilentlyContinue).Count
$kcgViews = Test-Path (Join-Path $dest "frontend\kingcmaioa-web-monorepo-framework\apps\kingcmaioa-web-apps-main\src\views\kcg")
$kcgPacks = @(Get-ChildItem (Join-Path $dest "business") -Directory -Filter "kcg-*").Count

Copy-Item (Join-Path $root "tools\license\settings-customer.xml") (Join-Path $dest "settings-customer.xml") -Force
Write-Host "Customer source package ready: $dest"
Write-Host "  example *.java = $exampleJava"
Write-Host "  views/kcg      = $kcgViews"
Write-Host "  kcg-* packs    = $kcgPacks"
Write-Host "Give customer settings-customer.xml (platform deps still from private Maven)."
