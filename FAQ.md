# FAQ

## Why Visitor?

Visitor lets one inventory contain different artifact types while reports are added as separate visitor classes.

## Where is double dispatch?

Double dispatch happens inside each artifact accept method. For example, Weapon.accept calls visitor.visit(this), so Java chooses the Weapon overload.

## Why Memento?

Memento saves a hero state before a dangerous event and restores it later without exposing the saved fields to Caretaker.

## Why can Caretaker not read HeroMemento fields?

HeroMemento getters are package-private and Caretaker is in another package. Caretaker only stores and returns snapshots.
