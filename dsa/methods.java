

public class methods{
    public static void printwelcomemessage(){
        System.out.println("Hellow World");
    }
    public static void add(int a, int b){
        System.out.println(a+b);
    }
    public static void  isEven(int no){
        if(no %2 == 0){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
    public static void getmaximum(int a, int b){
        if(a>b){
            System.out.println(a);
        }else{
            System.out.println(b);
        }
    }
    public static void calculatepercentage(double num, double total){
        double p = (num/total)*100;
        System.out.println(p);
    }
    public static void adds(int a, int b){
        System.out.println(a+b);
    }
    public static void adds(int a, int b, int c){
        System.out.println(a+b+c);
    }
    public static void main(String[] args) {
        printwelcomemessage();
        add(2,5);
        System.out.println("Enter number:");
        isEven(10);
        getmaximum(5,100);
        calculatepercentage(50, 100);
        adds(2,3);
        adds(5,6,7);
    }
}