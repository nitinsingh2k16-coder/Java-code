import java.util.*;
public class swap{

    public static void reverse( int numb[]){
        int first=0, last= numb.length-1;
        while( first<last){

            int temp= numb[last];
            numb[last]= numb[first];
            numb[first]= temp;

            first++;
            last--;
        }
    }

    public static void main(String args[]){
        int numb[]= { 12,23,36,45,56,67,78,98};
        reverse(numb);

        for(int i=0; i<numb.length; i++){
            System.out.println(numb[i]);
        }
        System.out.println();
    }
}