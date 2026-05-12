# Assignment Summary

Implement Visitor and Memento inside Chronomancer's Vault.

## Visitor

Inventory contains mixed artifact types. Inventory.accept(visitor) walks every artifact. Each artifact calls visitor.visit(this). Concrete visitors add new reports without changing artifact classes.

Implemented visitors:

- GoldAppraiser
- EnchantmentScanner
- CurseDetector
- WeightCalculator

## Memento

Hero creates HeroMemento snapshots. Caretaker stores snapshots but cannot inspect them. Hero restores itself from HeroMemento.

Saved state:

- hp
- mana
- gold
- inventory

## Demo

Main creates two heroes, runs ChronomancerEngine, appraises vault artifacts, saves a hero snapshot, triggers a vault trap, restores the hero, and prints VaultRunResult.
