import java.util.*;
public class UpdateMarks{

    public static void update( int marks[]){
        for (int i=0; i<marks.length; i++){
            marks[i]= marks[i] + 1;
        }
    }
    public static void main (String args[]){
        int marks[]= {45, 65, 89};
        update(marks);

        //To print marks
        for(int i=0; i<marks.length; i++){
            System.out.println("updated marks are "+ marks[i]);
        }
         System.out.println();
    }
}