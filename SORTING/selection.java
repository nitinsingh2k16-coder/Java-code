//Selection Sort is a simple sorting algorithm that repeatedly finds the smallest element from
//  the unsorted part of the array and places it at the beginning.
//time complexity= 0(n2).

import java.util.*;
public class selection{

    public static void arrange_arr(int arr[]){
        for(int i=0; i<arr.length; i++){
            int MinPos= arr[i];     // instead of arr[i] we can wrote i.

            for (int j=i+1; j<arr.length; j++){
                if(arr[MinPos] < arr[j]){
                    MinPos= j;
                }
            }
            int temp= arr[MinPos];
            arr[MinPos]= arr[i];
            arr[i]= temp;
           

        }

    }

    public static void printArr(int arr[]){
        for(int k=0; k<arr.length; k++){
            System.out.print(arr[k]+" ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        int arr[]={4,84,98,34,32};
        arrange_arr(arr);
        printArr(arr);
    }
}