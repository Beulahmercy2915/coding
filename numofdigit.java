import java.util.*;
public class numofdigit{
    static int numofdigit(int n){
        if(n<10){
            return 1;
        }
        else
        return 1+numofdigit(n/10);
    }
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     int n = in.nextInt();
     System.out.println(numofdigit(n));
}
}
