import java.util.Scanner;
public class studentMarksGrade {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int stu_marks;
        System.out.println("Enter Marks (0-100) : ");
        stu_marks =sc.nextInt();

        if (stu_marks >=90 && stu_marks <=100){
            System.out.println("A");
        }
        else if (stu_marks >=80 && stu_marks <=89){
            System.out.println("B");
        } else if (stu_marks >=70 && stu_marks <=79) {
            System.out.println("C");
        }
        else if (stu_marks >=60 && stu_marks <=69){
            System.out.println("D");
        }
        else if(stu_marks <60){
            System.out.println("Fail");
        }
        else {
            System.out.println("Invalid choice choose between 1-100");
        }
sc.close();
    }
}
