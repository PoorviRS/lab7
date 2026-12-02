public class AppTest {
    public static void main(String[] args){
        int a = 30;
        int b = 20;
        int sum = a+b;
        System.out.println("testing java application");
        System.out.println("value of a "+a);
        System.out.println("value of b "+b);
        System.out.println("calculated sum: "+sum);
        if(sum == 50){
            System.out.println("Test passed");
        }
        else{
            throw new RuntimeException("test failed");
        }
    }
    
}
