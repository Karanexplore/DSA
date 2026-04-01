// Find duplicate number in array

import java.util.HashSet;

public class Demo4 {

    public static void duplicate(int arr[]) {

        HashSet<Integer> H = new HashSet<>();
        HashSet<Integer> dup = new HashSet<>();

        for(int num : arr){
            if(!H.add(num)){
                dup.add(num);
            }
        }

        if(dup.isEmpty()){
            System.out.println("No Duplicate Element Found");
        }else{
            System.out.println("Duplicate Elements are : "+dup);
        }
    }

    public static void main(String args[]) {
        int arr[] = { 10, 50, 20, 60, 10, 80, 60, 70 };

        duplicate(arr);
    }
}





// this is also find duplicate element in array 

/*  
public class Demo4{
    public static void duplicate(int arr[]){
        int dup = 0;
        int n = arr.length;

        for(int i = 0;i < n; i++){
            for(int j = i+1; j < n; j++){
                if(arr[i] == arr[j]){
                    dup = arr[j];
                }
            }
        }
        System.out.println(dup);

    }
    public static void main(String args[]){
     int arr[] = {10, 20, 40, 60, 50, 40};
     duplicate(arr);
    }
}
*/

























