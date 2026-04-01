public class Demo3 {
    public static void reverse(int arr[]) {   // Reverse of Array
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

    }

    public static void printArray(int arr[]) {  // Print Array 
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String args[]) {
        int arr[] = { 10, 50, 90, 60, 30 };

        reverse(arr);
        printArray(arr);
    }
}