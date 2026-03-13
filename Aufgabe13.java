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
public class Aufgabe13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Eingabe");
        int n = scan.nextInt();
        int[] divisors =findDivisors(n);
        //print result
        for(int i=0; i< divisors.length;i++){
            System.out.print(divisors[i]+" ");
        }
        
        
        
        
    }
    public static int[] findDivisors(int n){
        int count =0;
        
        for(int i =1; i<=n;i++){
            if(n%i==0){
                count++;    
            }
        }
        int[] divisors= new int[count];
        int index = 0;
        for(int i =1; i<=n;i++){
            if(n%i==0){
                divisors[index]=i;
                index++;
            }
        }
        return divisors;
    }
}
