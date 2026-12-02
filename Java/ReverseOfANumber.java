public class ReverseOfANumber {
    public static void main(String[] args) {
        // int n = 98764;
        // int n = 10098;
        int n = 9000;
        int rev = 0;

        while(n > 0){
            int last = n  % 10;
            rev = (rev * 10) + last;

            n = n / 10;
        }
        System.out.println(rev);
    }
}
