import java.util.*;
public class MainClass {
  
   static int sumofarr(int n,int a[]){
     if(n==0){
       return 0;
     }
    else
       return a[n-1]+sumofarr(n-1,a);
   }
   public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     int n = in.nextInt();
     int []a=new int[n];
     for(int i=0; i<n; i++)
      a[i]=in.nextInt();
      
      System.out.println(sumofarr(n,a,0));
   
  }
}                                                                                                   
    

