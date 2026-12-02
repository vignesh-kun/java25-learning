class pattern5{
    public static void main(String[] args){
        int n = 4;
        int x = -1;
        
        System.out.print(" ");
        for(int i = 1; i<= 5; i++){
            n = n-1;
            for(int k = n; k>=0; k--){
                System.out.print(" ");
            }
            System.out.print(" *");
            for(int j = x; j>=0; j--){
                System.out.print(" ");
            }
            
            System.out.print(" ");
            if(x>=0){
                System.out.print("*");
            }
            x = x+2;
            
            System.out.println("");
        }
        System.out.println("* * * * * * * ");
    }
}