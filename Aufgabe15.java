/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arrayandarraylist;

import java.util.ArrayList;
import java.util.Random;
/**
 *
 * @author ap479
 */
public class Aufgabe15 {
    public static void main(String[] args) {
        /*
       ArrayList<Integer> a1=new ArrayList<Integer>();
       ArrayList<Integer> a2=new ArrayList<Integer>();
       Random rand= new Random();
       for(int i =1;i<=20;i++){
           a1.add(rand.nextInt(50) +1);
           a2.add(rand.nextInt(50) +1);
       }
             
                  System.out.println("ArrayList"+ a1);
                  System.out.println("ArrayList"+ a2);
                  for(int i=a1.size()-1;i>0;i--){
                      if(a2.contains(a1.get(i))){
                          a1.remove(i);}
                  }
                          System.out.println("A1 final list"+a1);
                          System.out.println("Array List enthaelt "+ a1.size()+" Elemente");
                          
                          
                    */  
                  ArrayList<Integer> a1 = new ArrayList<Integer>();
                  ArrayList<Integer> a2 = new ArrayList<Integer>();
                  for(int i =1; i<=20;i++){
                       a1.add((int)(Math.random() * 50)+1);
                      a2.add((int)(Math.random() * 50)+1);
                  }
                  System.out.println("ArrayList"+a1);
                  System.out.println("ArrayList"+a2);
                  
                  for(int i=a1.size()-1;i>0;i--){
                      if(a2.contains(a1.get(i))){
                          a1.remove(i);
                      }
                  }
             System.out.println("A1 final list"+a1);
                          System.out.println("Array List enthaelt "+ a1.size()+" Elemente");  
    }
}
