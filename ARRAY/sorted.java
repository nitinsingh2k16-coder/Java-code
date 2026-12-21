import java.util.*;
public class sorted{

    public static int findLenth( int numb[], int key){
        int start=0, end=numb.length-1;
       while( start <=end) {
        int mid= (start + end)/2;

            if(numb[mid]==key){
            return mid;
            }

            else if(numb[mid]<key){
               start= mid+1;
            }
            
            else(numb[mid]>key){
            end= mid-1;
        }
        }
        return -1;
       
    }

    public static void main (String args[]){
        int numb[]= { 12,23,34,45,56,67,78,89};

        Scanner sc= new Scanner(System.in);
        int key= sc.nextInt();

        System.out.println( findLenth ( numb, key));
    }
}