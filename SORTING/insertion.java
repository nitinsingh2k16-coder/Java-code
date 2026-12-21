import java.util.*;
public class insertion{

    public static void sort_arr(int arr[]){
        for(int i=1; i<arr.length; i++){
            int curr= arr[i];
            int prev= i-1;
            while(prev>=0 && arr[prev]> curr){
                arr[prev+1]= arr[prev];
                prev--;
            }
              arr[prev+1]= curr;
        }
    }
    public static void PrintArr(int arr[]){
        for(int j=0; j<arr.length;j++){
            System.out.print(arr[j]+ " ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        int arr[]= {34,56,12,76,98,33};
        sort_arr(arr);
        PrintArr(arr);
    }
}