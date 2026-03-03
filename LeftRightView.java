import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class LeftRightView {

    public static void main(String[] args) {
1
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.right = new Node(5);
        root.right.right = new Node(4);

        printLeftRightView(root);
    }

    public static void printLeftRightView(Node root) {

        if(root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        System.out.print("Left View: ");
        while(!queue.isEmpty()) {

            int size = queue.size();

            for(int i = 0; i < size; i++) {

                Node temp = queue.poll();

             
                if(i == 0)
                    System.out.print(temp.data + " ");

                if(temp.left != null)
                    queue.add(temp.left);

                if(temp.right != null)
                    queue.add(temp.right);
            }
        }

    
        queue.add(root);
        System.out.println();
        System.out.print("Right View: ");

        while(!queue.isEmpty()) {

            int size = queue.size();

            for(int i = 0; i < size; i++) {

                Node temp = queue.poll();

             
                if(i == size - 1)
                    System.out.print(temp.data + " ");

                if(temp.left != null)
                    queue.add(temp.left);

                if(temp.right != null)
                    queue.add(temp.right);
            }
        }
    }
}
