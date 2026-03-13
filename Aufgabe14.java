/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

import java.util.ArrayList;

/**
 *
 * @author ap479
 */
public class Aufgabe14 {
    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<Integer>();
        for(int i = 0; i<=15; i++){
            a1.add((int)(Math.random() * 100)+1);
        }
        System.out.println("Zufällige Werte "+a1);
        //variables to call the gerade and ungerade array lists
        ArrayList<Integer> geradeList = gerade(a1);
        ArrayList<Integer> ungeradeList = gerade(a1);
        //geradeList is a variable which store sthe return array list named gerade...
       /* Without return
gerade(a1);        // list created and LOST
System.out.println( ??? ); // nothing to print

✅ With return
ArrayList<Integer> geradeListe = gerade(a1);
System.out.println(geradeListe);*/
       
        System.out.println("gerade"+geradeList);
        System.out.println("Ungerade"+ungeradeList);
        
    }
//creating a method which is in the form array list or returns a array list
public static ArrayList<Integer> gerade(ArrayList<Integer> a1 ){
    ArrayList<Integer> gerade= new ArrayList<Integer>();
    for(int i = 0; i< a1.size(); i++){
        if(a1.get(i)%2 ==0){
            gerade.add(a1.get(i));
        }
        
    }
    return gerade;
}

public static ArrayList<Integer> ungerade(ArrayList<Integer> a1 ){
    ArrayList<Integer> ungerade= new ArrayList<Integer>();
for(int i = 0; i< a1.size(); i++){
        if(a1.get(i)%2 !=0){
            ungerade.add(a1.get(i));
}
        
}
return ungerade;
}
}