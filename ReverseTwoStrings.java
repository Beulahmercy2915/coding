 public class ReverseTwoStrings {
	public static void main(String[] args) {
	    String s1 = "Hello";
	    String s2 = "World";
	    
	    String rev1 = "";
	    String rev2 = "";
	    
	    for (int i = s1.length() -1; i >= 0; i--){
	        rev1 = rev1 + s1.charAt(i);
	        
	    }
	        for (int i = s2.length() - 1; i >= 0; i--){
	            rev2 = rev2 + s2.charAt(i);
	        }
	        System.out.println("Reversed first string: " + rev1);
	        System.out.println("Reversed second string: " + rev2);
	        
	    
} 
    
}
