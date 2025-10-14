/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fantacygames;

/**
 *
 * @author Siphesihle Masuku
 */
public class FantacyGames {

    public static void main(String[] args) {
           Dragon dragon = new Dragon("Smaug", 120, 20, 15);
        Phoenix phoenix = new Phoenix("Fawkes", 80, 18,32 );

        System.out.println("=== Creature Details ===");
        dragon.displayInfo();
        phoenix.displayInfo();
        System.out.println();

        System.out.println("=== Battle Start ===");
        dragon.roar();
        dragon.attack(phoenix);
        phoenix.attack(dragon);
        dragon.attack(phoenix);
        phoenix.attack(dragon);
        dragon.attack(phoenix);
        System.out.println();

        System.out.println("=== Final Stats ===");
        dragon.displayInfo();
        phoenix.displayInfo();
    }
    }

