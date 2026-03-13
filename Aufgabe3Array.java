/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufgabe3Array {

    public static void main(String[] args) {
        double[] num = {2.2, 5.3, 1.4, 3.0, 2.7, 4.2, 5.5, 6.8};
        double[] num2 = new double [4];
        for(int k =0; k<num2.length; k++){
          int   i = k*2; //Using i = 2 * k in code is just using this simple math rule to jump over the array in steps of 2 positions for each pair.
//we need only 4 pairs so to jump we need this.
            double summe = num[i] + num[i+1];
            System.out.println(num[i]+"+"+num[i+1]);  
            num2[k] = summe;
            System.out.println(summe);
        }
    }
}
