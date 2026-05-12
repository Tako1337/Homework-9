package com.narxoz.rpg.artifact;

public class GoldAppraiser implements ArtifactVisitor {
    private int totalValue;

    public int getTotalValue() {
        return totalValue;
    }

    @Override
    public void visit(Weapon weapon) {
        int price = weapon.getValue() + weapon.getAttackBonus() * 12;
        totalValue += price;
        System.out.println("GoldAppraiser: weapon " + weapon.getName() + " resale value = " + price + " gold");
    }

    @Override
    public void visit(Potion potion) {
        int price = potion.getValue() + potion.getHealing() * 3;
        totalValue += price;
        System.out.println("GoldAppraiser: potion " + potion.getName() + " resale value = " + price + " gold");
    }

    @Override
    public void visit(Scroll scroll) {
        int price = scroll.getValue() + scroll.getSpellName().length() * 8;
        totalValue += price;
        System.out.println("GoldAppraiser: scroll " + scroll.getName() + " resale value = " + price + " gold");
    }

    @Override
    public void visit(Ring ring) {
        int price = ring.getValue() + ring.getMagicBonus() * 20;
        totalValue += price;
        System.out.println("GoldAppraiser: ring " + ring.getName() + " resale value = " + price + " gold");
    }

    @Override
    public void visit(Armor armor) {
        int price = armor.getValue() + armor.getDefenseBonus() * 10;
        totalValue += price;
        System.out.println("GoldAppraiser: armor " + armor.getName() + " resale value = " + price + " gold");
    }
}
