package com.narxoz.rpg;

import com.narxoz.rpg.artifact.Inventory;
import com.narxoz.rpg.artifact.Potion;
import com.narxoz.rpg.artifact.Scroll;
import com.narxoz.rpg.artifact.Weapon;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.vault.ChronomancerEngine;
import com.narxoz.rpg.vault.VaultRunResult;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Homework 9 Demo: Visitor + Memento ===");

        Inventory armanInventory = new Inventory();
        armanInventory.addArtifact(new Weapon("Training Saber", 35, 5, 4));
        armanInventory.addArtifact(new Potion("Small Mana Flask", 20, 1, 10));

        Inventory danaInventory = new Inventory();
        danaInventory.addArtifact(new Scroll("Apprentice Fire Scroll", 45, 1, "Fire Spark"));

        Hero arman = new Hero("Arman", 120, 60, 18, 8, 150, armanInventory);
        Hero dana = new Hero("Dana", 85, 110, 12, 5, 90, danaInventory);

        ChronomancerEngine engine = new ChronomancerEngine();
        VaultRunResult result = engine.runVault(List.of(arman, dana));

        System.out.println();
        System.out.println("Final printed summary: " + result);
    }
}
