// Find the maximum and minimum Element in Array

import java.util.*;

public class Demo2 {
    public static void maximum(int arr[]){  // this is for Maximum
    int max = Integer.MIN_VALUE;
    for(int i = 0; i < arr.length; i++){
        if(arr[i] > max){
            max = arr[i];
        }
    }
    System.out.println("Maximum Element is : "+max);
}

    public static void minimum(int arr[]){   // this is for Minimum
        int min = Integer.MAX_VALUE;

        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("Minimun Element is : "+min);
    }
    public static void main(String args[]){
     int arr[] = {10, 90, 70, 50, 30};
     maximum(arr);
     minimum(arr);
    }
}
