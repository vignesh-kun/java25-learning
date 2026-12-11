public class diamond{
    public static void main(String[] args){
        int x = 1;
        for(int i=1; i<=4; i++){
            for(int j=1; j>i; j--){
                System.out.print("- ");
            }
            for(int j=x; j<=7; j++){
                System.out.print("* ");
                x += 2;
            }
            System.out.println("");
        }
    }
}