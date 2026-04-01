// kadan's algorithm Maximum sum subarray

public class Demo6 {

    public static void main(String args[]) {

        int arr[] = { -1, -2, -3, 4, -5 };

        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for (int i = 0; i < arr.length; i++) {
            currSum = currSum + arr[i];
            if (currSum > maxSum) {
                maxSum = currSum;
            }
            if (currSum < 0) {
                currSum = 0;
            }
        }
        System.out.println(maxSum);
    }
}

// Maximum sum subarray

/*
 public class Demo6 {
    public static void main(String args[]){
        int arr[] = {-1,-2,-3,4,-5};
        int maxSum = Integer.MIN_VALUE;
        
        for(int i = 0; i < arr.length; i++){
            int sum = 0;
            for(int j = i; j < arr.length; j++){
                sum = sum+arr[j];
                if(sum > maxSum){
                    maxSum = sum;
                }
            }
        }
        
        System.out.println(maxSum);
    }
}
    */
  
 



// if All value are negetiveee

/*
public class Demo6{
    public static void main(String args[]){
        int arr[] = {-5, -2, -8};
        int maxSum = arr[0];
        int currSum = arr[0];
        
        for(int i = 0; i < arr.length; i++){
            currSum = Math.max(arr[i], currSum+arr[i]);
            maxSum = Math.max(maxSum, currSum);
        }
        System.out.println(maxSum);
    }
}
 */