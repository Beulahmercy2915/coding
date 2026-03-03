class Ticket{
    String  Name = "Pappu";
    int Age = 20;
    String Gender = " Female";
    String From = " villupuram";
    String To = " Chennai Egmore";

    public void Booking(){
        System.out.println("welcome to chennai");

    }
}
class Seat extends Ticket{
    String compartment = "D1";
    int Seatnumber = 102;
    public void Booking(){
        System.out.println("reserved seat");
    }

}
public class example{
    public static void main(String[] args) {    
        Ticket t = new Ticket();
        t.Booking();
        System.out.println(t.Age);
        System.out.println(t.From);
        System.out.println(t.To);

        Seat s = new Seat();
        s.Booking();
        System.out.println("Seatnumber");

    }   
}
