class Node {
  int data;
  Node next;
}

class LinkedList {
  Node head = null, tail = null;
  public void insertEnd(int data) {
      Node n = new Node();
      n.data = data;
      if (head == null) {
          head = tail = n;
      } else {
          tail.next = n;
          tail = n;
      }
  }
  public void insertBegin(int data) {
      Node n = new Node();
      n.data = data;
      n.next = head;
      head = n;
      if (tail == null) {
          tail = n;
      }
  }
  public void insertAtPos(int pos, int data) {
      if (pos <= 1) {
          insertBegin(data);
          return;
      }
      Node n = new Node();
      n.data = data;
      Node temp = head;
      for (int i = 1; i < pos - 1 && temp != null; i++) {
          temp = temp.next;
      }
      if (temp == null || temp.next == null) {
          insertEnd(data);
          return;
      }
      n.next = temp.next;
      temp.next = n;
  }
  public void deleteBegin() {
      if (head != null) {
          head = head.next;
          if (head == null) tail = null;
      }
  }
  public void deleteEnd() {
      if (head == null) return;
      if (head.next == null) {
          head = tail = null;
          return;
      }
      Node temp = head;
      while (temp.next.next != null) {
          temp = temp.next;
      }
      temp.next = null;
      tail = temp;
  }
  public void display() {
      Node temp = head;
      while (temp != null) {
          System.out.print(temp.data + " ");
          temp = temp.next;
      }
      System.out.println();
  }
}

public class LinkedListOperations {
  public static void main(String[] args) {
      LinkedList l = new LinkedList();

      System.out.println("The list is :");
      l.insertEnd(10);
      l.insertEnd(20);
      l.insertEnd(30);
      l.display();

      System.out.println("After adding the element at begin :");
      l.insertBegin(2);
      l.display();

      System.out.println("After inserting the element at spec pos :");
      l.insertAtPos(3, 15); // insert 15 at position 3
      l.display();

      System.out.println("After deleting the first element :");
      l.deleteBegin();
      l.display();

      System.out.println("After deleting the last element :");
      l.deleteEnd();
      l.display();
  }
}








