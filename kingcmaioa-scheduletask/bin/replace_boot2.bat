@echo off
echo 当前脚本替换项目代码替换为Boot2代码。
echo 替换脚本依赖 PowerShell，如未启用请开启后重新执行脚本。
echo 当前脚本目录：%~dp0..。
pause
echo 正在替换 Java 文件中的文本...
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0replace.ps1"
echo 替换完成。
pause