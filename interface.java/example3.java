interface Student{
    int a=10;
   public static final String name="sravs";
   public static final float f=3.4f;
   public static final long d=150000; 
   void writeexam();
}
class Engineeringstudent implements Student{
    public void writeexam(){
System.out.println("writing code");
    }
} 
class Medicalstudent implements Student{
    public void writeexam(){
        System.out.println("biology writing");
    }
}
public class example3 {
public static void main(String[]args){
    Medicalstudent m=new Medicalstudent();
    m.writeexam();
    Engineeringstudent e=new Engineeringstudent();
    e.writeexam();
    System.out.println(Student.a);
    System.out.println(Student.name);
    System.out.println(m.d);
    System.out.println(e.f);
}
    
}
