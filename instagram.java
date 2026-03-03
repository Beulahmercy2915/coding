class  Account{
    String name;
    int age;
    String bio;
    public void Greeting(){
        System.out.println("Account created");

    }
}
public class instagram{
    public static void main(String[] args){
        Account a1 = new Account();
        a1.name = "srmv";
        a1.age = 20;
        a1.bio = "JOY";
        System.out.println(a1.name + " " +  a1.age + " " + a1.bio);
        a1.Greeting();


        Account a2 = new Account();
        a2.name = "srm";
        a2.age = 30;
        a2.bio = "jesus";
        System.out.println(a2.name + " " +  a2.age + " "+ a2.bio);
        a2.Greeting();
    }
}
