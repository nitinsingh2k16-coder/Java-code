import java.util.*;

public class prime {

     void PrimeRange(){
         int start=10 ; int end= 50;
         for(int i= start; i<=end; i++){
            int count=0;
            for(int j=1; j<=i; j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(i);
            }
         }

        }
    public static void main(String args[]){
        prime obj= new prime();
        obj.PrimeRange();
        
    }
}
// int count=0;
// for(int j=1;j<=i;j++){
//     if(i%j==0)
//         count++;
// }
// // if(count==2)
// System.out.println(i);
// }
//     public static void main(String args[]){
// priimeRange obj= new primeRange();
// obj.printPrime();
