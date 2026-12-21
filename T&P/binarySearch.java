public class binarySearch {

    int search(int arr[], int key){
        int low =0;
        int high= arr.length-1;

        while(low<=high){

            int mid= (low+ high)/2;

            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]<key){
                low =mid+1;
            }
            else{
                high=mid-1;
           }
        }
        return-1;
    }
    public static void main(String args[]){
        binarySearch obj= new binarySearch();
        int arr[]={10,12,23,45,65};
        for(int i=0; i<arr.length; i++){

            Arrays.sort(arr[]);
        }
        int res= obj.search(arr, 65);
         if (res !=-1){
            System.out.println(res);
         }
         else{
            System.out.println("not found");
         }
    }
}
