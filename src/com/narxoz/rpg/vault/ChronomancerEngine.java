package com.narxoz.rpg.vault;

import com.narxoz.rpg.artifact.Armor;
import com.narxoz.rpg.artifact.CurseDetector;
import com.narxoz.rpg.artifact.EnchantmentScanner;
import com.narxoz.rpg.artifact.GoldAppraiser;
import com.narxoz.rpg.artifact.Inventory;
import com.narxoz.rpg.artifact.Potion;
import com.narxoz.rpg.artifact.Ring;
import com.narxoz.rpg.artifact.Scroll;
import com.narxoz.rpg.artifact.Weapon;
import com.narxoz.rpg.artifact.WeightCalculator;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.HeroMemento;
import com.narxoz.rpg.memento.Caretaker;
import java.util.List;

public class ChronomancerEngine {
    public VaultRunResult runVault(List<Hero> party) {
        System.out.println();
        System.out.println("--- Chronomancer's Vault opens ---");
        printParty("Party before entering", party);

        Inventory vaultInventory = buildVaultInventory();
        System.out.println();
        System.out.println("Mixed artifact inventory created. Artifacts: " + vaultInventory.size());

        System.out.println();
        System.out.println("--- Visitor report 1: Gold Appraiser ---");
        GoldAppraiser goldAppraiser = new GoldAppraiser();
        vaultInventory.accept(goldAppraiser);
        System.out.println("GoldAppraiser total = " + goldAppraiser.getTotalValue() + " gold");

        System.out.println();
        System.out.println("--- Visitor report 2: Enchantment Scanner ---");
        EnchantmentScanner enchantmentScanner = new EnchantmentScanner();
        vaultInventory.accept(enchantmentScanner);

        System.out.println();
        System.out.println("--- Visitor report 3: Curse Detector ---");
        CurseDetector curseDetector = new CurseDetector();
        vaultInventory.accept(curseDetector);
        System.out.println("CurseDetector cursed artifacts = " + curseDetector.getCursedCount());

        System.out.println();
        System.out.println("--- Visitor report 4: Weight Calculator open-closed proof ---");
        WeightCalculator weightCalculator = new WeightCalculator();
        vaultInventory.accept(weightCalculator);
        System.out.println("WeightCalculator total weight = " + weightCalculator.getTotalWeight());

        Caretaker caretaker = new Caretaker();
        Hero targetHero = party == null || party.isEmpty() ? null : party.get(0);
        int mementosCreated = 0;
        int restoredCount = 0;

        if (targetHero != null) {
            System.out.println();
            System.out.println("--- Memento: saving hero state before time trap ---");
            System.out.println("Before save: " + targetHero);
            HeroMemento snapshot = targetHero.createMemento();
            caretaker.save(snapshot);
            mementosCreated++;
            System.out.println("Time crystal stored snapshots = " + caretaker.size());

            System.out.println();
            System.out.println("--- Vault trap changes hero state ---");
            targetHero.takeDamage(45);
            targetHero.spendMana(20);
            targetHero.spendGold(35);
            targetHero.getInventory().addArtifact(new Ring("Cracked Time Ring", 90, 1, 7));
            System.out.println("After trap: " + targetHero);

            System.out.println();
            System.out.println("--- Rewind from HeroMemento ---");
            HeroMemento rewindPoint = caretaker.undo();
            targetHero.restoreFromMemento(rewindPoint);
            restoredCount++;
            System.out.println("After rewind: " + targetHero);
            System.out.println("Time crystal stored snapshots = " + caretaker.size());
        }

        printParty("Party after vault run", party);
        VaultRunResult result = new VaultRunResult(vaultInventory.size(), mementosCreated, restoredCount);
        System.out.println();
        System.out.println("--- Vault result ---");
        System.out.println(result);
        return result;
    }

    private Inventory buildVaultInventory() {
        Inventory inventory = new Inventory();
        inventory.addArtifact(new Weapon("Blade of Frozen Seconds", 120, 8, 14));
        inventory.addArtifact(new Potion("Sunrise Healing Potion", 40, 2, 25));
        inventory.addArtifact(new Scroll("Scroll of the Void Clock", 80, 1, "Void Clock"));
        inventory.addArtifact(new Ring("Ring of Echoed Mana", 150, 1, 9));
        inventory.addArtifact(new Armor("Guardian Plate of Midnight", 110, 24, 13));
        return inventory;
    }

    private void printParty(String title, List<Hero> party) {
        System.out.println();
        System.out.println("--- " + title + " ---");
        if (party == null || party.isEmpty()) {
            System.out.println("No heroes available");
            return;
        }
        for (Hero hero : party) {
            System.out.println(hero);
        }
    }
}
