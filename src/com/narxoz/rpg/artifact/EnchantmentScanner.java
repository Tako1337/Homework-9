package com.narxoz.rpg.artifact;

public class EnchantmentScanner implements ArtifactVisitor {
    @Override
    public void visit(Weapon weapon) {
        System.out.println("EnchantmentScanner: " + weapon.getName() + " holds battle energy +" + weapon.getAttackBonus());
    }

    @Override
    public void visit(Potion potion) {
        System.out.println("EnchantmentScanner: " + potion.getName() + " contains healing essence +" + potion.getHealing());
    }

    @Override
    public void visit(Scroll scroll) {
        System.out.println("EnchantmentScanner: " + scroll.getName() + " stores spell " + scroll.getSpellName());
    }

    @Override
    public void visit(Ring ring) {
        System.out.println("EnchantmentScanner: " + ring.getName() + " radiates magic bonus +" + ring.getMagicBonus());
    }

    @Override
    public void visit(Armor armor) {
        System.out.println("EnchantmentScanner: " + armor.getName() + " carries protection aura +" + armor.getDefenseBonus());
    }
}
