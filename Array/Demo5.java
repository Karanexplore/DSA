// Find Two Sum of array 

public class Demo5 {

    public static void twoSum(int arr[], int target) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " " + arr[j]);

                    // System.out.println(i+" "+j); This is for Index

                }
            }
        }
    }

    public static void main(String args[]) {
        int arr[] = { 2, 7, 11, 15, 3, 6 };
        int target = 9;

        twoSum(arr, target);

    }
}
