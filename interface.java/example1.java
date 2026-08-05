interface Vehicle{
    void start();
    }
    class Car implements Vehicle{
        public void start(){
            System.out.println("car started");
        }
    }
    class Bike implements Vehicle{
        public void start(){
            System.out.println("bike started");
        }
    }
    public class example1{
        public static void main(String[]args){
            Bike e=new Bike();
            e.start();
            Car c=new Car();
            c.start();
        }
    }