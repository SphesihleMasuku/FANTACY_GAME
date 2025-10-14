/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fantacygames;

/**
 *
 * @author Siphesihle Masuku
 */
class Phoenix extends Creature {
    private boolean hasRevived;

    public Phoenix( String name, int health, int attackPower, int par2) {
        super(name, health, attackPower);
        this.hasRevived = false;
    }
    
    
    @Override
    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            if (!hasRevived) {
                hasRevived = true;
                health = 50; // Phoenix revives with 50 health
                System.out.println(name + " has been defeated... but it rises from the ashes with 50 health!");
            } else {
                health = 0;
                System.out.println(name + " has been defeated permanently!");
            }
        } else {
            System.out.println(name + " has " + health + " health left.");
        }
    }
    
}
