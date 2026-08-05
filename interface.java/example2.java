interface Father{
    void love(); //abstract method
}
interface Mother{
    abstract void money();
}
class Child implements Father,Mother{ //multiple inheritance supports
    public void love(){
        System.out.println("mother loves");
    }
    public void money(){
        System.out.println("Mother gives money");
    }
}
public class example2 {
    public static void main(String[]args){
    Child c=new Child();
    c.love();
    c.money();
}  }
