/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufgabe5Array {
    public static void main(String[]args){
        //using char array the numbers ic chnged to letters..in the question of the number is reserved 
        // a sentence generates as java changes num to letters 
        char[] num = {33, 114, 101, 119, 104, 99, 115, 32, 111, 115, 32, 116, 104, 99, 105, 110, 32, 114, 97, 
103, 32, 116, 115, 105, 32, 97, 118, 97, 74, 32, 116, 105, 109, 32, 110, 101, 114, 101, 
105, 109, 109, 97, 114, 103, 111, 114, 80};
        for(int i = num.length-1; i>=0; i--)
            System.out.print((char)num[i]);
        
        
    }
   
}
