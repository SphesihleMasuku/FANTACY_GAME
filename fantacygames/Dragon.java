/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fantacygames;

/**
 *
 * @author Siphesihle Masuku
 */
 class Dragon extends Creature {
    
    private int firePower;

    public Dragon(String name, int firepower, int health, int attackPower) {
        super(name, health, attackPower);
        this.firePower = firepower;
    }
    
    
    @Override
    public void attack(Creature target) {
        int totalDamage = attackPower + firePower;
        System.out.println(name + " breathes fire at " + target.name + " for " + totalDamage + " damage!");
        target.takeDamage(totalDamage);
    }

    public void roar() {
        System.out.println(name + " roars mightily! The ground shakes!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fire Power: " + firePower);
    }
    
    
    
}
