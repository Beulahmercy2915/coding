
class Student {

    private String name;
    private int age;
    private double cgpa;
    Stu(String n, int r, double c, int a){
        name=n;
        reg = r;
        cgpa = c;
        age = a;
    }
    void getdata (){
        System.out.println("name"+ name)
        
    }
   

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

   

   
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getCgpa() {
        return cgpa;
    }

  
}


public class StudentDetails {
    public static void main(String[] args) {

        Student s = new Student();

       
        s.setName("Beulah Mercy");
        s.setAge(20);
        s.setCgpa(8.7);
        

      
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Age: " + s.getAge());
        System.out.println("Student CGPA: " + s.getCgpa());
       
    }
}

