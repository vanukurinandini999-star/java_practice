public class circlee{
    final double PI = 3.14;

    double calculatearea(int radius){
        return PI * radius * radius;
    }

    public static void main(String[] args){
        circlee c =new circlee();
        System.out.println("Area of circle is:"+c.calculatearea(5));
    }
}
