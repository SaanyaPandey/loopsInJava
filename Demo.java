/*Use of LOOPS IN JAVA. */
/*Mainly FOR LOOP , WHILE LOOP , DO-WHILE LOOP. */

import java.util.Scanner;
class Demo{
   public static void main(String[] args){
    //FOR LOOP
    //For printing numbers from 1 - 100
    for(int i = 0; i<=100; i++){
      System.out.println(i);
    }
    
    //WHILE LOOP
    //While loop fo printing numbers from 100 - 1
    int j = 100;
    while(j>=1){
      System.out.println(j);
      j--;
    }

    //DO-WHILE LOOP
    //Do-While loop for printing numbers from 100 - 1
    int k = 100;
    do{
      System.out.println(k);
      k--;
    }while(k >= 1);
  }
}