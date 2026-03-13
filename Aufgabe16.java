/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufgabe16 {
    public static void main(String[] args) {
        ShoppingList s = new ShoppingList();
        s.addItem("apple", 3);
        s.addItem("bread", 1);
        s.addItem("batteries", 4);
        
        s.printList();
        s.removeItem("apple");
        s.removeItem("chocolate");
        s.printList();
    }
}
        
    
   

