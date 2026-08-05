interface Remote{
    void on();
    void off();
}
class Television implements Remote{
    public void On(){
        System.out.println("switch on tv");
    }
    public void off(){
System.out.println("Switch off tv");
    }
}
public class example4 {
    public static void main(String[]args){
        Television t=new Television();
        t.On();
        t.off();
    }
    
}
