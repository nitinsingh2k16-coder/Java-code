import java.util.*;
public class menu{

    public static int linear_search  (String list[], String key){
    for(int i=0; i<list.length; i++){
        if( list[i].equals(key)){
            return 1;
        }
    } 
    return -1;
    }

    public static void main (String args[]){
    String list[]= {"poha ", "idli" ,"dosa ", "momo"};
   // String key= "lassi";
   Scanner sc= new Scanner(System.in);
   String key= sc.nextLine();

    int index= linear_search(list, key);
    if( index==-1){
        System.out.println(" Bhagg jaa ***** ");
    }
    else{
        System.out.println( "coming soon");
    }

    }

}