public class pattern6{
    public static void main(String[] args){
        int x = -1;
        int y =1;
        for(int i = 1; i<=4; i++){
            for(int j = x; j>=0; j--){
                System.out.print(" ");
            }
            x = x+1;
            for(int k=y; k<=7; k++){
                System.out.print("* ");
            }
            y = y+2;
            System.out.println("");
        }
    }
}