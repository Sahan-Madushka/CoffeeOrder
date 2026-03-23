/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author Sahan Panditharathna
 */
interface Coffee {
    void prepare();
}

class Latte implements Coffee {
    public void prepare() {
        System.out.println("Preparing Latte");
    }
}

class Espresso implements Coffee {
    public void prepare() {
        System.out.println("Preparing Espresso");
    }
}

class CoffeeFactory {
    public Coffee getCoffee(String type) {
        if(type.equalsIgnoreCase("latte"))
            return new Latte();
        else if(type.equalsIgnoreCase("espresso"))
            return new Espresso();
        return null;
    }
}
