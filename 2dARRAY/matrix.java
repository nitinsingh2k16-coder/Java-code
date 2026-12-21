import java.util.*;
public class matrix{

    public static void main(String args[]){
          int arr[][]=  new int [3][3];    // initailizing the value of arr by 0.
          Scanner sc= new Scanner(System.in);      //Taking an input from user.
          int n= arr.length , m= arr[0].length;

          for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j]= sc.nextInt();   // Taking inputs and stores in the matix.
            }
          }
          for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
          }
    }
}