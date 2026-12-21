import java.util.*;

public class armstrong {
    void print_armstrong(){
        int num=153;
        int original= num;
         int sum=0;

        while(num>0){
            int digit= num%10;
            sum+= digit *digit*digit;
            num/=10;
        }
        if(original==sum){
            System.out.println("armstrong numb");

        }else{
            System.out.println("not armstrong numb");
        }
    }
 
public static void main(String args[]){
    
    armstrong obj= new armstrong();
    obj.print_armstrong();
}}
