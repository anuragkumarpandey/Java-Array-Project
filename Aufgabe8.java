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
public class Aufgabe8 {
    public static void main(String[] args) {
        int[] a1 ={7, 10, 3, 5, 12, 8, 1, 19, 14, 2, 23, 27};
        //to get the size of even and odd arys
        int evenCount=0;
        int oddCount=0;
        for(int num: a1){
            if(num%2==0){
                evenCount++;
               
            }else{
                oddCount++;
            }
        }
        //arrys
        int [] gerade= new int[evenCount];
        int [] ungerade= new int[oddCount];
        int e=0;
        int o=0;
        for(int num:a1){
            if(num%2==0){
                gerade[e]=num;
                e++;
            }else{
                ungerade[o]=num;
                o++;
            }
            
        }
        System.out.println(Arrays.toString(gerade));
        System.out.println(Arrays.toString(ungerade));
    }
            
}

