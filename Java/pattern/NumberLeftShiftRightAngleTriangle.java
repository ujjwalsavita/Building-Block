public class NumberLeftShiftRightAngleTriangle {
    public static void main(String[] args) {
        int n = 9;
        int k = 1;

        for(int i = 1; i <= n; i++){
            // pattern
            for(int j = 1; j <= i ;j++){
                System.out.print(k + " ");
                k++;

                
                // if(i == 1){
                //     System.out.print(1 + " ");
                // }
                // // else if(i % 2 == 0){
                // else if((i & 1) == 0){
                //     System.out.print(i*i + " ");
                // }
                // else{
                //     System.out.print(i*2 + " ");
                // }


                // System.out.print(i + " ");


                // System.out.print(j + " ");


                // System.out.print(k + " ");
                // k++;
            }
            // line break;
            k++;
            System.out.println();
        }
    }
}