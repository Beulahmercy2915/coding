import java.util.*;
class node{
    int data;
    node add;
    node prev;
    node (int x){
        data=x;
        add=null;
        prev = null;
    }
}

public class node
{
    static node head=null;
    static node tail=null;
    static void insert(int x){
        node nn = new node(x);
        if(head==null){
            head=nn;
            tail=nn;
        }
        else{
            tail.add=nn;
            nn.prev = tail;
            nn.add = head;
            head.prev = nn;
            tail=nn;
        }
    }
    static void display(){
        node temp = head;
        while(head!=null){
            System.out.println(temp.prev);
            System.out.println(temp.data);
            System.out.println(temp.add);
            temp=temp.add;
        }
    }
	public static void main(String[] args) {
	    Scanner in = new Scanner(System.in);
	    
	    int n=in.nextInt();
	    for(int i=1;i<=n;i++){
	        int x = in.nextInt();
	        insert(x);
	    }
	    display();
	}
}
