import java.util.*;
public class overloading{

    public static int add (int a, int b){//method name int 
        return a+b;
    }
    public static float add (float a,float b){  //method name float
        return a+b;
    }  
    public static void main(String args[]){
        System.out.println(add(2,6));  //calling add
        System.out.println(add(2.5f ,5.5f)); //calling add
    }

}
// two different method name