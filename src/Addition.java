import java.util.Scanner;

public class Addition {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a + b;    
        System.out.println("Sum of two numbers is: " + sum);
    }
}
