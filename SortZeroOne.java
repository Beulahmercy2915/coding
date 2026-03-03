

public class SortZeroOne {

    public static void main(String[] args) {

        int[] arr = {1, 0, 1, 0, 0, 1};

        int countZero = 0;

        // Step 1: Count zeros
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) {
                countZero++;
            }
        }

        // Step 2: Fill zeros
        for(int i = 0; i < countZero; i++) {
            arr[i] = 0;
        }

        // Step 3: Fill ones
        for(int i = countZero; i < arr.length; i++) {
            arr[i] = 1;
        }

        // Print sorted array
        System.out.println("Sorted Array:");
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}