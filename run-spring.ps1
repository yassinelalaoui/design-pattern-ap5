param(
    [Parameter(Position = 0)]
    [ValidateSet('before', 'annotation')]
    [string]$Profile = 'annotation',
    [Parameter(Position = 1)]
    [ValidateSet('user', 'admin', 'intrus')]
    [string]$Role = 'user'
)

$ErrorActionPreference = 'Stop'
$projectRoot = $PSScriptRoot
$mavenCache = Join-Path $projectRoot '..\maven-cache'
$dependencyRoots = @(
    (Join-Path $mavenCache 'org\springframework'),
    (Join-Path $mavenCache 'org\aspectj'),
    (Join-Path $mavenCache 'commons-logging')
)
$jars = Get-ChildItem -Path $dependencyRoots -Filter '*.jar' -File -Recurse |
    Select-Object -ExpandProperty FullName
$classpath = (@((Join-Path $projectRoot 'spring-aop-demo\target\classes')) + $jars) -join [IO.Path]::PathSeparator

& java -cp $classpath org.sid.springaop.SpringAopApplication $Profile $Role
if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}
