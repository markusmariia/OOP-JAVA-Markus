param([Parameter(Mandatory=$true)][ValidateSet('1','2','3','4')][string]$Lab)
$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
$directory = "lab$Lab"
$build = Join-Path $directory 'build'
New-Item -ItemType Directory -Force $build | Out-Null
$sources = @(Get-ChildItem (Join-Path $directory 'src') -Filter '*.java' -Recurse | ForEach-Object { $_.FullName })
& javac -encoding UTF-8 -d $build $sources
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java '-Dfile.encoding=UTF-8' -cp $build testclasses.TestBanking
exit $LASTEXITCODE
