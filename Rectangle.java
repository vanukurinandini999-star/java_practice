public class Rectangle{
    double area(int length,int breadth){
        return length*breadth;
    }
    int perimeter(int length,int breadth){
        return 2*(length+breadth);
    }
    public static void main(String[] args){
        Rectangle r = new Rectangle();
        System.out.println("Area of rectangle is:"+r.area(4,5));
        System.out.println("Perimeter of rectangle is:"+r.perimeter(3,2));
    }
}
