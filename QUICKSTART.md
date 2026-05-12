# Quickstart Guide - Homework 9

## Prerequisites

Java 17 or later.

Check version:

```bash
java -version
javac -version
```

## Compile and run

macOS or Linux:

```bash
mkdir -p out
find src -name "*.java" | xargs javac -d out
java -cp out com.narxoz.rpg.Main
```

Windows Command Prompt:

```cmd
mkdir out
javac -d out src\com\narxoz\rpg\artifact\*.java src\com\narxoz\rpg\combatant\*.java src\com\narxoz\rpg\memento\*.java src\com\narxoz\rpg\vault\*.java src\com\narxoz\rpg\*.java
java -cp out com.narxoz.rpg.Main
```

Windows PowerShell:

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.narxoz.rpg.Main
```

## VS Code

Open the homework-rpg-9 folder. Install Extension Pack for Java. Open Main.java and press Run.
