@echo off
if exist "%~dp0gradle\wrapper\gradle-wrapper.jar" (java -classpath "%~dp0gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*) else (echo Wrapper JAR missing. Run gradle wrapper --gradle-version 8.7 & exit /b 1)
