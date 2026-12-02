public class pattern4{
    public static void main(String[] args){
        int n = 4;
        for(int i = 1; i <= 5; i++){
            n = n-1;
            for(int k = n; k>=0; --k){
                System.out.print(" ");
            }
            for(int j = 5; j>=0; --j){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
}