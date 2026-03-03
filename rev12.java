import java .util.*;
public class rev12{
    static int decitobi(int n){
        if (n==0){
            return 0;
        }
        else
        return n%2+(10*decitobi(n/2));
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        System.out.println(decitobi(n));

    }
}
