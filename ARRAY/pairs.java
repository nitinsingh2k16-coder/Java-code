import java.util.*;
public class pairs{
    public static void pair_num(int num[]){
        int tp=0;

        for(int i=0; i<num.length; i++){
            int curr= num[i];
            for(int j=i+1; j<num.length; j++){
                System.out.print("(" + curr +","+ num[j]+ ") " );
                tp++;
            }
            System.out.println();
        }
        System.out.println("total pair = "+ tp);
    }
    public static void main(String args[]){
        int num[]={1,2,3,4,5,6,7,8,9};
        pair_num(num);

    }
}