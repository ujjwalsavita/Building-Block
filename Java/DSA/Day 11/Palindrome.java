public  class Palindrome{
    public static void main(String[] args) {
        // int []arr = {34,3,4,2,5,67,7,3,7,38,2,84,8,36,2,525,2,637,7};
        int []arr ={1,2,3,4,5,5,4,3,2,1};
        int st = 0;
        int end  = arr.length - 1;
        int f = 0;
        while(st <= end){

            if(arr[st] != arr[end]){
                System.out.println("it is not palindrom");
                f= 1;
                break;
            }

            st++;
            end--;
        }


        if(f == 0){
            System.out.println("it is palindrome");
        }

    }
}