/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week8_1;

class Fruit{
    String color;
    String taste;
    int price;
    
    void display(){
        System.out.println("Color of the Fruit is "+color);
        System.out.println("Taste of the Fruit is "+taste);
        System.out.println("Price of the Fruit is "+price);
    }
}
public class Week8_1 {

    public static void main(String[] args) {
        Fruit apple=new Fruit();
        apple.color="Red";
        apple.taste="Sweet";
        apple.price=200;
        apple.display();
        
        System.out.println();
        
        Fruit Orange=new Fruit();
        Orange.color="Orange";
        Orange.taste="Tangy";
        Orange.price=100;
        Orange.display();
        
        System.out.println();
        
        Fruit Banana=new Fruit();
        Banana.color="Yellow";
        Banana.taste="Sweet";
        Banana.price=60;
        Banana.display();
    }
    
}
