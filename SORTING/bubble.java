//Bubble Sort is a simple sorting algorithm that repeatedly compares adjacent elements in an array and 
// swaps them if they are in the wrong order. 
// This process continues until the array becomes sorted.

import java.util.*;
public class bubble{

    public static void bubbleSort( int arr[]){  
     //here we use void to return nthg. If i have to return its return type i have to take some date like int or anything.
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){

                
                if(arr[j]> arr[j+1]){
                int temp= arr[j];
                arr[j]= arr[j+1];
                arr[j+1]= temp;
                }
            }
        }
    }

    public static void PrintArr (int arr[]){
        for(int k=0; k<arr.length; k++){
            System.out.print(arr[k]+" ");
        }
        System.out.println();

    }

    public static void main(String args[]){
        int arr[]= {8,5,9,3,5,1,7};
        bubbleSort(arr);
        PrintArr(arr);
    }
}
