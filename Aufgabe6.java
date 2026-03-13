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
public class Aufgabe6 {
    public static void main(String[] args) {
     //   int [] num1={1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
     int num1[]={21,22,23,24,25};
    //imp this lastNum 
      int lastNum= num1[num1.length-1];
      for(int i =num1.length-1; i>=1;i--){
         num1[i]=num1[i-1]; 
         
      }   
       num1[0]=lastNum;
          System.out.println(Arrays.toString(num1));
      }
}
