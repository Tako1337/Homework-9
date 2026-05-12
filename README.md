# Homework 9 — Chronomancer's Vault

Готовый Java-проект для задания Visitor + Memento.

## Что реализовано

- Visitor pattern для Weapon, Potion, Scroll, Ring, Armor
- 4 concrete visitors:
  - GoldAppraiser
  - EnchantmentScanner
  - CurseDetector
  - WeightCalculator
- Memento pattern для Hero
- HeroMemento без public getters
- Caretaker хранит snapshots как opaque values
- ChronomancerEngine показывает полный demo flow
- Main.java создает 2 heroes и запускает vault demo

## Запуск

```bash
javac -d out $(find src -name "*.java")
java -cp out com.narxoz.rpg.Main
```

## Windows Command Prompt

```cmd
mkdir out
javac -d out src\com\narxoz\rpg\artifact\*.java src\com\narxoz\rpg\combatant\*.java src\com\narxoz\rpg\memento\*.java src\com\narxoz\rpg\vault\*.java src\com\narxoz\rpg\*.java
java -cp out com.narxoz.rpg.Main
```

## GitHub

```bash
git init
git add .
git commit -m "Complete homework 9 visitor and memento"
git branch -M main
git remote add origin YOUR_REPOSITORY_URL
git push -u origin main
```
