import java.util.*;
public class assign{

    public static boolean repeat( int numb[]){
        for (int i=0; i<numb.length; i++){
            int start= numb[i];
            for(int j=i+1; j<numb.length; j++){
                int next= numb[j];
                if(start==next){
                    return true;
                }
            }
        }
            return false;

    }

    public static void main (String args[]){
        int numb[]= {11,45,23,85,75,63};
       boolean result= repeat(numb);
        System.out.println(result);
    }
}