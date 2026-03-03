import java.util.*;

public class Paraentesis{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Stack<Character> st = new Stack<>();
            for (char c : s.toCharArray()) {
            if (c=='(' || c=='{' || c=='[') st.push(c);
            else if (!st.isEmpty() &&
                    ((c==')' && st.peek()=='(') ||
                     (c=='}' && st.peek()=='{') ||
                     (c==']' && st.peek()=='['))) st.pop();
            else if (c==')'||c=='}'||c==']') { 
                System.out.println("Invalid"); 
                return; 
            }
        }
        System.out.println(st.isEmpty() ? "Valid" : "Invalid");
    }
}