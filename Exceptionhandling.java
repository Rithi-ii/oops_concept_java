import java.util.Scanner;
public class Exceptionhandling {
    public static void main(String[] args) {
        int a;
        int b;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value");
        a=sc.nextInt();
        System.out.println("Enter the value");
        b=sc.nextInt();
        try{
            System.out.println("Division of two number:"+a/b);

        }
        catch(ArithmeticException d){
            System.out.println("b value must be greater than 0 ");
        }
        catch(Exception e){
            System.out.println("Other error is ocuured");
        }
        finally{
            sc.close();
        }

    }
    
}
