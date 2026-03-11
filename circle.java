public class circle{
    double Calculate_area(int r){
        double area = 3.14 * r * r;
        return area;
    }

    public static void main(String[] args){
        circle c = new circle();
        System.out.println("Area of circle is:"+ c.Calculate_area(5));
    }
}



    
 