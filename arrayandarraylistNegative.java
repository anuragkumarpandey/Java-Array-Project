/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thirdproject;

import java.util.ArrayList;

/**
 *
 * @author ap479
 */
public class arrayandarraylistNegative {

    public static void main(String[] args) {
        float[] values = {-12f, 3.6f, -2.2f, 7f, -1f, 0f, 1.1f, -8.9f, -5.4f, 14f, 8f};
    
          ArrayList<Float> negativeDecimals = getNegativeDecimals(values);
          
          System.out.println("negative decimal numbers");
          System.out.println(negativeDecimals);
        }
        public static ArrayList<Float> getNegativeDecimals(float[] array) {
ArrayList<Float> result = new ArrayList<>();

for(float value : array){
    if (value< 0 && value%1 != 0){
        result.add(value);
    }
}
return result;
        }
   } 

