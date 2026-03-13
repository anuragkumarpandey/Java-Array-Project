/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

import java.util.Scanner;

/**
 *
 * @author ap479
 */
public class Aufgabe12 {
    public static void main(String[] args) {
        //12.a)
    int[] a1= new int[10];  
       a1= fillArray(a1);
    //  for(int i=0; i<10;i++){
         // System.out.println(a1[i]+" ");
         Scanner scan = new Scanner(System.in);
          System.out.println("input the length");
         int length = scan.nextInt();
         int[] array = createArray(length);
        // for(int i = 0; i< array.length; i++){
     //   System.out.print(array[i]+" ");}
      
    printArray(array);
    }
    
    public static int[] fillArray(int[]array){
       //java internally does int[ array = a1;
       
        for(int i = 0; i<array.length;i++){
        array[i]= (int)(Math.random() *10);
        }
     
    
    return array;
    }
    //12.b)
    public static int[] createArray(int length){
        int[]arr = new int[length];
        arr= fillArray(arr);
        return arr;
    }
    public static void printArray(int[] array) {

        System.out.print("Array contents: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

}