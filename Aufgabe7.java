/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

import java.util.Arrays;




/**
 *
 * @author ap479
 */
public class Aufgabe7 {
    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5};
        int []a2 ={6, 7, 8, 9, 10, 11, 12};
        int[] a3= new int[a1.length+a2.length];
        for(int i=0;i<a1.length;i++){
            a3[i]=a1[i];
        }
        for(int j =0;j<a2.length;j++){
            a3[a1.length+j]=a2[j];
        }
        System.out.println(Arrays.toString(a3));
    }
 
}
