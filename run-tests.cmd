@echo off
rem Runs the tests with Maven. Any arguments are passed on, for example:
rem   run-tests.cmd "-Dcucumber.filter.tags=@smoke" -Dheadless=true
rem If Java or Maven is not installed, the copies bundled with IntelliJ IDEA are used.
setlocal
cd /d "%~dp0"
for /d %%D in ("%ProgramFiles%\JetBrains\IntelliJ IDEA*") do set "IDEA=%%D"
if not defined JAVA_HOME if defined IDEA set "JAVA_HOME=%IDEA%\jbr"
set "MVN=mvn"
where mvn >nul 2>nul || set "MVN=%IDEA%\plugins\maven-plugin\lib\maven3\bin\mvn.cmd"
call "%MVN%" clean test %*
exit /b %ERRORLEVEL%
