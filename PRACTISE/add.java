import java.util.Scanner;

class add{

    public static void main(String[]args){
        Scanner s=new Scanner(System.in);

        System.out.println("numbers are mention below");
        int num1,num2,num3,sum;
       
        System.out.println("enter three numbers");
        num1=s.nextInt();
        num2=s.nextInt();
        num3=s.nextInt();
        sum=num1+num2+num3;
        
        System.out.println(sum);
    }
}

