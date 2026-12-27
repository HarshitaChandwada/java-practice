import java.util.Scanner;
public class practicequestion2 {
    static void main() {
        System.out.println("Taking output from user");
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        double a= sc.nextDouble();
        System.out.println("Enter a number");
        double b= sc.nextDouble();
        double average= a+b%2;
        System.out.println(average);
    }
}
