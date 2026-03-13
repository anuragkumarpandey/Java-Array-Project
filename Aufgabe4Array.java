/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

/**
 *
 * @author ap479
 */
public class Aufgabe4Array {
        public static void main(String[] args) {
int [] a ={3,2,4};
int [] b ={5,1,2};
//call the methods using arrays
   int [] sum = addition(a,b);
   int vektorProduct = multiplication(a,b);
   
   //output #
            System.out.println("Vektor addtion " + sum[0]+" "+sum[1]+" "+sum[2]);
            System.out.println("Vektor multiplikation " + vektorProduct);
}

public static int[] addition(int[] a, int[] b){ //this methods gives an array using also array as parameters
    

    int [] result = new int [a.length];

    for(int i = 0; i <a.length;i++){

        result[i] = a[i] + b[i];

    
}
    return result;
}  
    //method for vektprmultiplication
// rule for vektor product = a1b1+a2b2+c1c2 = ...only one number..remeber vektor multiplication rule
    public static int multiplication(int[] a, int[] b){ //the method returns normals but uses array as parameters
        
       int sum = 0;  

    for(int i = 0;i<a.length; i++ ){
   sum =  sum + a[i] * b[i];
  
    }
    return sum;
        }
}
