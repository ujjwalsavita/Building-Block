public class Swaping {
    public static void main(String[] args) {
        int a = 440;
        int b = 554;
        
        System.out.println("Before swapping");
        System.out.println("a =" + a);
        System.out.println("b =" + b);

        System.out.println("After swapping");
        // method 1
        // int t = b;
        // b = a;
        // a = t;

        // method 2
        // a = a + b;
        // b = a - b;
        // a = a - b;
        
        // method 3
        a = a * b;
        b = a / b;
        a = a / b;
        System.out.println("a =" + a);
        System.out.println("b =" + b);

    }
}
