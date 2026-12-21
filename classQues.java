import java.util.*;

public class classQues {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("Enter Number Of Soldier:");
       int n=sc.nextInt();
       int lucky=0;
       int unlucky=0;
     

       while(n!=0){
        
        int weapons=sc.nextInt();
       if(weapons%2==0){
          lucky++;
       }else{
        unlucky++;
       }
       n--;
       }
       if(lucky>unlucky){
        System.out.println("READY FOR BATTLE");
       }else{
        System.out.println("NOT READY ");
       }

    }
}