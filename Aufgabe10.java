/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufgabe10 {

    public static void main(String[] args) {
        int[] a1 = new int[100];
        for (int i = 0; i < a1.length; i++) {
            a1[i] = (int) (Math.random() * 100);
        }
        for (int i = 0; i < a1.length; i++) {
            System.out.println(a1[i] + " ");
        }
        boolean found17 = false;
        boolean found71 = false;

        for (int i = 0; i < a1.length; i++) {
            if (a1[i] == 17) {
                System.out.println("Position of 17 is " + i);
                found17=true;
            }
            if (a1[i] == 71) {
                System.out.println("Position of 71 is " + i);
                found71=true;
            }
        }
//final output
            if (found17&&found71){
                System.out.println("Both 17 and 71 are found");
            }else if(found17){
                System.out.println("17 is found");
            }else if(found71){
                System.out.println("71 is found");
            }else{
                System.out.println("Neither 17 nor 71 is found");
            }
        
        
    }
}
