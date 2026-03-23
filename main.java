/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sahan Panditharathna
 */
public class main {
    public static void main(String[] args) {
        CoffeeFactory factory = new CoffeeFactory();

        Coffee coffee1 = factory.getCoffee("espresso");
        coffee1.prepare();
        
        Coffee coffee2 = factory.getCoffee("latte");
        coffee2.prepare();
    }
}