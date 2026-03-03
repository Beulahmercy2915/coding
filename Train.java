class Ticket{
    String  Name = "Pappu";
    int Age = 21;
    public void Booking(){
        System.out.println("welcome to Maldives");

    }
}
class Seat extends Ticket{
    String compartment = "D1";
    int Seatnumber = 15;
    public void Booking(){
        System.out.println("reserved seat");
    }

}
class Food extends Ticket{
    String Name = "Poori";
    String Desert = "Browine";
    public void Booking(){
        System.out.println("Topnoch");

    }
}

public class Train{
    public static void main(String[] args) {
        Ticket t = new Ticket();
        t.Booking();
        System.out.println(t.Name);
        System.out.println(t.Age);

        Seat s = new Seat();
        s.Booking();
        System.out.println( s.Seatnumber);

        Food f = new Food();
        f.Booking();
        System .out.println(f.Name);
        System.out.println(f.Desert);

    }
}