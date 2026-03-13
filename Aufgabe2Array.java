/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufgabe2Array {
    public static void main(String[]args){
        double [] num = new double [1000];
        for ( int i = 0; i<num.length; i++){
            num[i] = -i;
        }
        for(int i = 0; i<num.length; i= i + 100){
            System.out.println(num[i]);
        }
    }
}
