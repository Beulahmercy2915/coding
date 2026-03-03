public class ASCIISumCalculator {
    public static int ASC11Sum(String... args) {
        int totalSum = 0;
        for (String arg : args) {
            for (char ch : arg.toCharArray()) {
                totalSum += (int) ch;
            }
        }
        return totalSum;
    }

    public static void main(String[] args) {
        String A = "65";
        String B = "66";
        String C = "67";

        System.out.println(ASC11Sum(A,B,C)); 
    }
}