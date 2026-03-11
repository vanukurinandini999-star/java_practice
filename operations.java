import java.util.Scanner;
class operations{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("choose the operation");
        System.out.println("1.Addition");
        System.out.println("2.subtarction");
        System.out.println("3.multiplication");
        System.out.println("4.division");
        int choice = s.nextInt();
        int a = 10; int b = 5;
        if(choice == 1){
            System.out.println(a+b);
        }
       else if(choice == 2){
            System.out.println(a-b);
        }
        else if(choice == 3){
            System.out.println(a*b);
        }
        else if(choice == 4){
            System.out.println(a/b);
        }
    }
}