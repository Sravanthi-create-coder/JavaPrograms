public class Example4{
    public static void main(String[] args){
        
        int[] arr={10,20,30,40};
         try{
System.out.println(arr[5]);
 } catch(ArrayIndexOutOfBoundsException e){
    System.out.println(e.getMessage());
    throw new ArrayIndexOutOfBoundsException("not exists");
 }
 finally{
    for(int i=0;i<arr.length-1;i++){
    System.out.println(arr[i]);
 }
} }
}