class vehicle{
    private String name;
    int Years;
    public void setName(String name){
        this.name=name;
    }
    public void setYears(int Years){
        this.Years=Years;
    }
    public String getName(){
return name;
    }
    public int getYears(){
        return Years;
    }
}
public class Example3 {
    public static void main(String[]args){
        vehicle v=new vehicle();
        v.setName("tar");
        v.setYears(10);
        System.out.println(v.getName()+ "\n" +v.getYears());

    }
}
