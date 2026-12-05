public class AlphabateLeftShiftRightAnagleTriangle {
    public static void main(String[] args) {
        int n = 9;

        // for(int i = 1; i <= n; i++){
        //     // pattern
        //     for(int j = 1; j <= i ;j++){
        //         System.out.print((char)(j+ 64) + " ");
        //     }
        //     // line break;
        //     System.out.println();
        // }

        for(int i = 1; i <= n ; i++){
            // pattern
            for(char ch = 'A'; ch <= (char)('A' + i - 1); ch++){
                System.out.print(ch+" ");
            }
            //linebreak;
            System.out.println();
        }
    }
}
