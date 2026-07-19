class Bank{
    private int balance;
    public void setBalance(int balance){
        if (balance>=0){
this.balance=balance;
        }else{
            System.out.println("invalid");
        }
    }
    public int getBalance(){
        return balance;
    }
}
public class Example2 {
    public static void main(String[]args){
        Bank b=new Bank();
        b.setBalance(10000);
        System.out.println(b.getBalance());
b.setBalance(-29000);
System.out.println(b.getBalance());
    }
}
