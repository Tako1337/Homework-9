package com.narxoz.rpg.artifact;

public class CurseDetector implements ArtifactVisitor {
    private int cursedCount;

    public int getCursedCount() {
        return cursedCount;
    }

    @Override
    public void visit(Weapon weapon) {
        boolean cursed = weapon.getAttackBonus() > 12 || weapon.getName().toLowerCase().contains("blood");
        print(weapon.getName(), cursed, "violent time echo");
    }

    @Override
    public void visit(Potion potion) {
        boolean cursed = potion.getHealing() < 20 || potion.getName().toLowerCase().contains("shadow");
        print(potion.getName(), cursed, "unstable alchemy");
    }

    @Override
    public void visit(Scroll scroll) {
        boolean cursed = scroll.getSpellName().toLowerCase().contains("void") || scroll.getSpellName().toLowerCase().contains("curse");
        print(scroll.getName(), cursed, "forbidden rune sequence");
    }

    @Override
    public void visit(Ring ring) {
        boolean cursed = ring.getMagicBonus() >= 10;
        print(ring.getName(), cursed, "overloaded magic circle");
    }

    @Override
    public void visit(Armor armor) {
        boolean cursed = armor.getWeight() > 20;
        print(armor.getName(), cursed, "heavy soul binding");
    }

    private void print(String name, boolean cursed, String reason) {
        if (cursed) {
            cursedCount++;
            System.out.println("CurseDetector: " + name + " is cursed because of " + reason);
        } else {
            System.out.println("CurseDetector: " + name + " is safe");
        }
    }
}
