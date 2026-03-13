/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thirdproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;

/**
 *
 * @author ap479
 */
public class ArrayGeburtstaglist {

    public static void main(String[] args) {
        ArrayList<String> nameOfPerson = new ArrayList<String>();
        nameOfPerson.add("Rohan");
        nameOfPerson.add("Sushant");
        nameOfPerson.add("Manoj");
        nameOfPerson.add("Anuj");
        nameOfPerson.add("Babita");
        System.out.println(nameOfPerson);
        System.out.println(nameOfPerson.get(0));
        System.out.println(nameOfPerson.get(2));
        System.out.println(nameOfPerson.get(4));
        //vorwärts
        ListIterator<String> myList = nameOfPerson.listIterator();
        System.out.println("Vorwärts ");
        while (myList.hasNext()) {
            System.out.println(myList.next());
        }
        //rückwärts
        System.out.println("Rückwärts");
        while (myList.hasPrevious()) {
            System.out.println(myList.previous());
        }
       
        ArrayList<String> nameOfGift = new ArrayList<String>();
        nameOfGift.add("Car");
        nameOfGift.add("Plane");
        nameOfGift.add("Bank");
        nameOfGift.add("Ball");
        nameOfGift.add("Jewellery");
//        nameOfGift.add(2,"Watch");
//        nameOfGift.remove(3);
        System.out.println(nameOfGift);
        
//     Geburtstaglsite 3   //assigning random gifts to random person
        int count = Math.min(nameOfPerson.size(), nameOfGift.size());
        Collections.shuffle(nameOfGift);
        for(int i = 0; i< count; i++){
        System.out.println(nameOfPerson.get(i) + "gets" + nameOfGift.get(i));
    }
}
}
