import java.util.Scanner;
public class convertInMeter {
    public static void main(String[] args){
        Scanner sc = new Scanner( System.in);
        System.out .println("Enter kilometer");
        int kilometer = sc.nextInt();
        int meter = (kilometer)*1000 ;
        System.out.println("kilometer into meter is : " + meter);
    }
}
