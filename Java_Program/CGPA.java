 import java.util.Scanner;
public class CGPA {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out .println("value1 :");
       float sub1 = sc.nextFloat();
       System.out .println("value2 :");
        float sub2 = sc.nextFloat();
       System.out .println("value3 :");
        float sub3 = sc.nextFloat();
        float sum = sub1 + sub2 + sub3 ;
        float cgpa = sum/3;
        System.out.println(" Your CGPA is : " + cgpa + " % ");


    }
}
