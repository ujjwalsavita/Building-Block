public class Pyramid {
    public static void main(String[] args) {
        int n = 9;

        for(int i = 1; i <= n ;i++){
            // space
            for(int s = 1; s <= n-i; s++){
                System.out.print("  ");
            }

            // pattern
            for(int j = 1; j <= 2*i -1; j++){
                System.out.print("* ");
            }
            // Line break;
            System.out.println();
        }
    }
}
