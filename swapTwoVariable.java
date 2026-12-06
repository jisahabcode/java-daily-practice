public class swapTwoVariable {
    static void main(String[] args) {
        int a = 50;
        int b = 100;

        System.out.println("Before Swapping");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        int temp = b;
        b = a;
        a = temp;

        System.out.println("After Swapping");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

   }
}
