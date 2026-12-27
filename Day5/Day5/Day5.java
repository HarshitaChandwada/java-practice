import java.util.Scanner;
public class Day5 {
    static void main() {
        System.out.println("Enter marks");
        Scanner sc= new Scanner(System.in);
        int total= 100;
        System.out.println("enter marks 1");
        double marks1= sc.nextDouble();
        System.out.println("Enter marks 2");
        double marks2= sc.nextDouble();
        System.out.println("Enter marks 3");
        double marks3= sc.nextDouble();
        System.out.println("Enter marks 4");
        double marks4= sc.nextDouble();
        System.out.println("Enter marks 5 ");
        double marks5= sc.nextDouble();
        double marks= marks1+marks2+marks3+marks4+marks5;
        double percentage= marks/total* 100;
        System.out.println(percentage);
    }
}
