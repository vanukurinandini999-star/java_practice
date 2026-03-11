import java.util.Scanner;
class input{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("enter the cost in rupees");
        int rupees = s.nextInt();
        double USD = rupees*0.011338;
        System.out.println(USD);
    }
}