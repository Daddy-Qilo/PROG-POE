Upgrade to Java 21 (LTS) — Project instructions

This repository contains a small Java project without a build tool (no pom.xml or build.gradle). The automated Copilot upgrade tools were unavailable in this environment, so follow these manual steps to install JDK 21, verify it, and compile/run the project on Windows (PowerShell).

Prerequisites
- Windows with administrative privileges (for system installs) or a user account that can run winget.
- Internet connection to download JDK.

1) Check current Java installation

Open PowerShell and run:

```powershell
java -version
javac -version
```

If these commands report that "java" or "javac" are not recognized, you need to install a JDK.

2) Install JDK 21 (recommended: winget)

Try one of these winget commands (pick the one that matches your package manager results):

```powershell
# Temurin (Eclipse Adoptium) JDK 21
winget install --id Eclipse.Temurin.21.JDK -e

# or Microsoft OpenJDK 21
winget install --id Microsoft.OpenJDK.21 -e
```

If winget isn't available or you prefer a manual installer, download Temurin/Adoptium or OpenJDK 21 from their websites and run the installer.

3) Set JAVA_HOME and update PATH (current session and persistently)

After installation, find the install path (example paths below may vary):
- Temurin typical path: C:\Program Files\Eclipse Adoptium\jdk-21
- Microsoft OpenJDK typical path: C:\Program Files\OpenJDK\jdk-21

For the current PowerShell session only:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21'  # adjust path if different
$env:Path = $env:JAVA_HOME + '\bin;' + $env:Path
```

To set it persistently for your user (so new shells inherit it):

```powershell
[Environment]::SetEnvironmentVariable('JAVA_HOME','C:\Program Files\Eclipse Adoptium\jdk-21','User')
$old = [Environment]::GetEnvironmentVariable('Path','User')
[Environment]::SetEnvironmentVariable('Path', "$old;C:\Program Files\Eclipse Adoptium\jdk-21\bin", 'User')
```

After setting environment variables, restart PowerShell (or log out/in) and verify:

```powershell
java -version
javac -version
```

Expected: version strings should mention 21.

4) Compile & run this project with Java 21

From the repository root (where `src` folder lives):

```powershell
# create output folder
mkdir .\bin

# compile with the Java 21 release target
javac --release 21 -d .\bin .\src\*.java

# run the Main class
java -cp .\bin Main
```

If compilation fails with language/flag errors, confirm the JDK is actually 21 (see step 3) and retry. If the project uses newer APIs not available in 21, additional changes may be required.

5) Running tests

This repo has `test\LoginPart2Test.java` but no build tool. To run JUnit tests you can either:
- Add a build tool (Maven or Gradle) and a pom/build.gradle with JUnit 5 dependencies (recommended). Or
- Download the JUnit JARs and run tests via the command line (more manual).

If you'd like, I can add a minimal `pom.xml` and Maven wrapper to make builds/tests reproducible and set Java 21 as the toolchain.

Notes & next steps
- The automated Copilot upgrade tools were unavailable (account plan restriction). I prepared these manual, repeatable steps to upgrade the runtime to Java 21.
- If you want, I can create a minimal `pom.xml` (Maven) or `build.gradle` (Gradle) and configure the toolchain/source/target to 21, then run tests automatically. Tell me which you prefer.

Contact
If anything fails, paste the exact output of `java -version`, `javac -version`, and the `javac` compile output and I'll diagnose the issue.