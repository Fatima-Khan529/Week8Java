/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week8_1;

class Fruit{
    String color;
    String taste;
    int price;
    
    Fruit(){
        color="Unknown";
        taste="Unknown";
        price=0;
    }
    Fruit(String c){
        color=c;
        taste="Unknown";
        price=0;
    }
    Fruit(String c, String t){
        color=c;
        taste=t;
        price=0;
    }
    Fruit(String c, String t, int p){
        color=c;
        taste=t;
        price=p;
    }
    
    void display(){
        System.out.println("Color of the fruit is "+color+", taste is "+taste+" and price is "+price);
        
    }
}
public class Week8_4 {
    public static void main(String [] args){
        Fruit m=new Fruit();
        Fruit n=new Fruit("red");
        Fruit s=new Fruit("green", "sour");
        Fruit q=new Fruit("yellow", "Sweet", 120);
        m.display();
        n.display();
        s.display();
        q.display();
    
    }
    
}
