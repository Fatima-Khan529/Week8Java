/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week8_1;
import java.util.*;
class Fruit{
    String color;
    String taste;
    int price;
    
    void setDetails(String c, String t, int p){
        color=c;
        taste=t;
        price=p;
    }
    
    void display(){
        System.out.println("Color of the fruit is "+color+", taste is "+taste+" and price is "+price);
        
    }
}
public class Week8_2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Fruit apple=new Fruit();
        System.out.println("Enter the color:");
        String c=sc.nextLine();
        System.out.println("Enter the taste:");
        String t=sc.nextLine();
        System.out.println("Enter the price:");
        int p=sc.nextInt();
        apple.setDetails(c, t, p);
        apple.display();
    }
}
