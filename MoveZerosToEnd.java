import java.util.Arrays;

public class MoveZerosToEnd {
    public static void moveZerosToRight(int[] arr) {
        int index = 0;
        for (int num : arr) {
            if (num != 0) {
                arr[index++] = num;
            }
        }
        while (index < arr.length) {
            arr[index++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 0, 3, 0};
        moveZerosToRight(arr);
        System.out.println(Arrays.toString(arr));  
    }
}
