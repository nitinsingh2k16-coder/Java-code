import java.util.*;
public class demo1{

    void Demo(int arr[]){  // no return type with parameter.
        //Printing the array.
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }

        System.out.println();
    }
 void Demo2(){    // No return type with no parameter.
    //Reversing the array.,
     int arr[]={12,32,89,75,45};
     for (int i=0;i<arr.length;i++){
        int first=0, last=arr.length-1;
        while(first<last){
            int temp= arr[first];
            arr[first]= arr[last];
            arr[last]= temp;
            first++;
            last--;
        }
     }
     for(int k=0;k<arr.length;k++){
     System.out.print(arr[k]+" ");
 
    }
    System.out.println();
  }
  
int Demo3(){    //Return type with no parameter.
    int nums[]={12,56,78,65,45};
    for(int i=0;i<nums.length-1;i++){
        for(int j=i+1; j<nums.length; j++){
            if(nums[i]==nums[j]){
                return 1;
            }
        }
    }
    return -1;
}

String Demo4(int arr[]){  //Return type with parameter.
    for(int i=0;i<arr.length;i++){
        Arrays.sort(arr);
        return "True";
    }
    return "False";
}


    public static void main(String args[]){
        int arr[]= {1,2,3,4,5};

        demo1 obj= new demo1();
        obj.Demo(arr);

        obj.Demo2();
        
         int result= obj.Demo3();
         System.out.println(result);

         String ans= obj.Demo4(arr);
         System.out.println(ans);

    }
}