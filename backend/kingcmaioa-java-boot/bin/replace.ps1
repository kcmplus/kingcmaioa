# ��ִ��bat�ű�
$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$rootDir = Split-Path -Parent $scriptDir

$map = @{
    'jakarta.annotation' = 'javax.annotation'
    'jakarta.validation' = 'javax.validation'
    'jakarta.servlet' = 'javax.servlet'
    'jakarta.websocket' = 'javax.websocket'
    'com.alibaba.druid.support.jakarta' = 'com.alibaba.druid.support.http'
    'org.springdoc.core.models.GroupedOpenApi' = 'org.springdoc.core.GroupedOpenApi'
    'org.springdoc.webmvc.core.providers.SpringWebMvcProvider' = 'org.springdoc.webmvc.core.SpringWebMvcProvider'
    'org.springdoc.core.utils' = 'org.springdoc.core'
    'jakarta.mail' = 'javax.mail'
    'jakarta.xml' = 'javax.xml'
    'org.apereo' = 'org.jasig'
    'org.glassfish.jaxb.runtime.v2.ContextFactory' = 'com.sun.xml.bind.v2.ContextFactory'
}

$utf8NoBom = [System.Text.UTF8Encoding]::new($false)

Get-ChildItem -Path $rootDir -Recurse -Filter *.java | ForEach-Object {
    $file = $_
    $content = Get-Content $file.FullName -Raw -Encoding UTF8
    $changed = $false
    foreach ($key in $map.Keys) {
        if ($content.Contains($key)) {
            $content = $content -replace [regex]::Escape($key), $map[$key]
            $changed = $true
        }
    }
    if ($changed) {
        [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
        Write-Host "�Ѹ���: $($file.FullName)"
    }
}
