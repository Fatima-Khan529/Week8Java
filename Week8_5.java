/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week8_1;

class FRUIT {
    String color;
    String taste;
    int price;

    FRUIT() {
        this("Unknown", "Unknown", 0);
    }

    FRUIT(String c) {
        this(c, "Unknown", 0);
    }

    FRUIT(String c, String t) {
        this(c, t, 0);
    }

    FRUIT(String c, String t, int p) {
        color = c;
        taste = t;
        price = p;
    }

    void display() {
        System.out.println(color + " " + taste + " " + price);
    }

    
}
public class Week8_5 {
    public static void main(String[] args) {
        FRUIT f1 = new FRUIT();
        FRUIT f2 = new FRUIT("Red");
        FRUIT f3 = new FRUIT("Green", "Sour");
        FRUIT f4 = new FRUIT("Yellow", "Sweet", 120);

        f1.display();
        f2.display();
        f3.display();
        f4.display();
    }
    
}
