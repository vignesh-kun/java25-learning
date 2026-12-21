import java.util.*;

public class infcalc{
    public static int opp(int opp, int a, int b){
        int result = 0;
        switch (opp) {
            case 1:
                result = a+b;
                break;
            case 2:
                result = a-b;
                break;
            case 3:
                result = a*b;
                break;
            case 4:
                result = a/b;
                break;
            default:
                System.err.println("Invalid opp");
                break;

        }
        return result;
    }
    public static void main(String[] args){
        System.out.println("Enter number : ");
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        System.err.println("Enter number: ");
        int n2 = sc.nextInt();
        System.err.println("Enter operator");
        int opp = sc.nextInt();
        int present_ans = opp(opp, n1, n2);
        int x = 1;
        while (x == 1){
            System.err.println("Enter new no?(0/1): ");
            int ans = sc.nextInt();
            switch(ans){
                case 1:
                    System.err.println("Enter number: ");
                    int n3 = sc.nextInt();
                    System.err.println("Enter opp: ");
                    opp = sc.nextInt();
                    present_ans = opp(opp, present_ans, n3);
                    break;
                case 0:
                    x = 0;
                    break;
                default: System.out.println("Invalid choice"); break;
            }
        }
        System.err.println("Result: "+ present_ans);

    }
}