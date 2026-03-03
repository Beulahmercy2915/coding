import java.util.*;
class b {
    public static void main(String arg[])
    {
        int arr[] = {90,80, 7, 1, 25};
        for(int i=0; i<5; i++)
        {
            
           for(int j=0; j<5; j++)
           {
           if (arr[i]<arr[j])
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
    
    System.out.println(Arrays.toString(arr));
    System.out.println("Middle : I" + arr[arr.length/2]);
    }
}  
