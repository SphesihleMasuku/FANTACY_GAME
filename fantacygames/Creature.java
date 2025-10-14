/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fantacygames;

/**
 *
 * @author Siphesihle Masuku
 */
public class Creature {
    
    protected String name;
    protected int health;
    protected int attackPower;

    public Creature(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }
    
    public void attack(Creature target){
         System.out.println(name + " attacks " + target.name + " for " + attackPower + " damage!");
        target.takeDamage(attackPower);
    }
    
    public void takeDamage(int amount){
         health -= amount;
        if (health <= 0) {
            health = 0;
            System.out.println(name + " has been defeated!");
        } else {
            System.out.println(name + " has " + health + " health left.");
        }   
    }
    
    public void displayInfo(){
         System.out.println("Name: " + name + " | Health: " + health + " | Attack Power: " + attackPower);
    }
    
    
    
    
    
}
