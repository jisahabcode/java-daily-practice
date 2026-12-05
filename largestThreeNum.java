import java.util.Scanner;
public class largestThreeNum {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int num1,num2,num3;
        System.out.println("Enter First Number: ");
        num1=sc.nextInt();
        System.out.println("Enter Second Number: ");
        num2=sc.nextInt();
        System.out.println("Enter Third Number: ");
        num3=sc.nextInt();
        if (num1 >= num2 && num1 >= num3) {
            System.out.println("Largest Number: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("Largest Number: " + num2);
        } else {
            System.out.println("Largest Number: " + num3);
        }
    }

}
