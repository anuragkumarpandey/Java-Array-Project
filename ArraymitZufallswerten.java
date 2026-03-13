/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thirdproject;

import java.util.Arrays;
import java.util.Random;

/**
 *
 * @author ap479
 */
public class ArraymitZufallswerten {
    public static void main(String[] args){
        Random rand =new Random();
        int[] num1 = new int[8];
        int[] num2 = new int[8];
        for(int i = 0; i < 8 ; i++){
//            ran dom formula = (max+min-1 ) + min;
            num1[i]= rand.nextInt(9)+1;
            num2[i]= rand.nextInt(9)+1;
        }
        System.out.println("Array1" +Arrays.toString(num1)); 
        System.out.println("Array2"+Arrays.toString(num1)); 
        System.out.println("Result ");
        System.out.println("Position \tvalue Araay1\tValue array2");
        for(int i=0; i<num1.length;i++){
            if(num1[i]!= num2[i]){
                System.out.println((i+1) +"\t\t"+ num1[i]+"\t\t" + num2[i]);
            }
        }
    }
}
