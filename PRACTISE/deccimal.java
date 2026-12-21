import java.util.*;
public class deccimal{

    public static void BinToDec(int BinNum){
       int  MyNum= BinNum ;
        int pow=0;
        int decimal=0;

        while(BinNum>0){
            int last_digit= BinNum%10;
            decimal= decimal+ (last_digit* (int)Math.pow(2, pow));

            pow++;
            BinNum= BinNum/10;
        }
        System.out.println("Decimal numb of "+ MyNum +" is = "+decimal);
    }
    public static void main(String []args){
        BinToDec(111);
    }
}