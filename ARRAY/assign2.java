import java.util.*;
public class assign2{

    public static  int find_numb(int numb[], int target){
        for (int i=0; i<numb.length; i++){
            if(numb[i]== target){

              return i;
            }
        }
        return -1;
    }
    
    public static void main (String args[]){
        int numb[]= {4,6,8,10,45,65,33};
        int n=numb.length;
        int numb2[]= new int[n]; 
        //when we initialize the array in above form then it store 0 in all places like {0,0,0,0,0} while in cpp it create only size.
        //  There is no value assign in cpp.
        int k=3;
        for(int i=k;i<numb.length;i++){
            numb2[i-k]=numb[i];
        }

        for(int i=0;i<k-1;i++){
            int ns=numb2.length;
            numb2[ns - k + i]=numb[i];
        }
        int target=45;
       int ans= find_numb(numb2, target);
       System.out.println(ans);
    }
}