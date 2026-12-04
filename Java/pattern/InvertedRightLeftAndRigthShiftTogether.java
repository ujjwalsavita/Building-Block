public class InvertedRightLeftAndRigthShiftTogether {
    public static void main(String[] args) {
        int n = 9;

        for(int i = 1; i <= n ; i++){
            // first pattern
            // pattern
            for(int j = 1;j <= n -i +1 ; j++){
                System.out.print("* ");
            }
            // space;
            for(int s = 1; s<= i-1;s++){
                System.out.print("  ");
            }

            // dusara vala pattern
            // space;
            for(int s = 1; s<= i-1;s++){
                if(s == 1) continue;
                System.out.print("  ");
            }

            // pattern
            for(int j = 1;j <= n -i +1 ; j++){
                if(i==1 && j == 1)continue;
                // if(j == 1) continue;
                System.out.print("* ");
            }
            // line break;
            System.out.println();
        }
    }
}
