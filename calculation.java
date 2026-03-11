import java.util.Scanner;
class calculation{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter principle");
        int P = s.nextInt();
        System.out.println("Time");
        int t = s.nextInt();
        System.out.println("Rate");
        int R = s.nextInt();
        int simpleinterest = P*t*R/100;
        System.out.println(simpleinterest);
    }
}
