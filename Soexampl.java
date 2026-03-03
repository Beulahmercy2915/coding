import java.util.Scanner;
class Node{
  int id;
  String name;
  String gender;
  Node next;
  public Node(int id,String name,String gender)
  {
    this.id=id;
    this.name=name;
    this.gender=gender;
    this.next=null;
  }
}

class LinkedList{
  Node head=null,tail=null;
  public void append(int id,String name,String gender){
    Node n=new Node(id,name,gender);
    if(head==null){
      head=n;
      tail=n;
    }
    else{
      tail.next=n;
      tail=n;
    }
  }

  public void display(){
    Node temp=head;
    System.out.printf("%4s%12s%8s\n","ID","Name","Gender");
    while(temp!=null)
    {''
      System.out.printf("%4d%12s%8s\n",temp.id,temp.name,temp.gender);
      temp=temp.next;
    }
  }
  
  public void middle()
  {
    Node temp=head;
    int count=0;
    while(temp!=null){}
      count++;
      temp=temp.next;
    }
    temp=head;
    int mid;
    if(count%2==0){
      mid=count/2;
    }
    else{
      mid=count/2+1;
    }
    for(int i=1;i<mid;i++){
      temp=temp.next;
    }
    System.out.println("The Middle Student in the List is");
    System.out.printf("%4s%12s%8s\n","ID "," Name "," Gender ");
    System.out.printf("%4d%12s%8s\n", temp.id,temp.name,temp.gender);

  }
}

public class Soexampl {
  public static void main(String[] args) {
    LinkedList l=new LinkedList();
    String answer;
    Scanner sc=new Scanner(System.in);
    do { 
      System.out.println("Enter the id: ");
      int id=sc.nextInt();
      sc.nextLine();

      System.out.println("Enter the name: ");
      String name=sc.nextLine();

      System.out.println("Enter the gender: ");
      String gender=sc.nextLine();

      l.append(id,name,gender);

      System.out.println("Do you want to add details of another student?Type yes/no ");
      answer=sc.nextLine();
    }while (answer.equalsIgnoreCase("Yes"));
    System.out.println("The details of the student are ");
    l.display();
    l.middle();
  }
}
