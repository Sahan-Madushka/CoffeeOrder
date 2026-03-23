/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sahan Panditharathna
 */
class CoffeeShop {
    private static CoffeeShop instance;

    private CoffeeShop() { }

    public static CoffeeShop getInstance() {
        if(instance == null) {
            instance = new CoffeeShop();
        }
        return instance;
    }
}