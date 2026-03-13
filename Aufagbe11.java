/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufagbe11 {

    public static void main(String[] args) {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 100);
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print( array[i]+" ");
        }
       int  pairCount=0;
        for (int i = 0; i < array.length-1; i++) {
        for(int j= i +1; j< array.length; j++){
            if( array[i]==array[j]){
                pairCount++;
            }
        }
        }
        System.out.println("");
        System.out.println("toal pair counts "+pairCount);
}
}