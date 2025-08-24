
import java.util.Scanner;
public class Percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of sub 1");
        float sub1 = sc.nextFloat();
        System.out.println("Enter the number of sub 2");
        float sub2 = sc.nextFloat();
        System.out.println("Enter the number of sub 3");
        float sub3 = sc.nextFloat();
        System.out.println("Enter the number of sub 4");
        float sub4 = sc.nextFloat();
        System.out.println("Enter the number of sub 5");
        float sub5 = sc.nextFloat();
        float sum = sub1 + sub2 + sub3 + sub4 + sub5;
        float total = 500;
        float per = (sum / total) * 100;
        System.out.println("Total = " + per +" % ");
    }
}
