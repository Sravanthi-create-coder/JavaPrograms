public class Example3 {
    public static void main(String[]args){
        int age=13;
        if(age<18){
            throw new ArithmeticException("not eligible");
        //throw new IllegalArgumentException("not eligible");
        //throw new NotEligibleException("not");
        }
        System.out.println("eligible");
    }
}
