class Student{
   private String name;
    private int age;
    private long salary;
    private float attendance;
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setSalary(long salary){
    this.salary=salary;
    }
    public void setAttendance(float attendance){
        this.attendance=attendance;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public long getSalary(){
        return salary;
    }
    public float getAttendance(){
        return attendance;
    }
}
public class Example1{
    public static void main(String[]args){
        Student e=new Student();
        e.setName("sravs");
        e.setAge(31);
        e.setSalary(20000);
        e.setAttendance(3.8f);
        System.out.println(e.getName());
        System.out.println(e.getAttendance());
        System.out.println(e.getSalary());
        e.getAge();
 }
}