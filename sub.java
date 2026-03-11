interface Vehicle{
    void speed();
}
class Car implements Vehicle{
    public void speed(){
        System.out.println("Speed:250km/h");
    }
}
class Bike implements Vehicle{
    public void speed(){
        System.out.println("Speed:50km/h");
    }
}
class sub{
    public static void main(String[] args){
        Vehicle c=new Car();
        Vehicle b=new Bike();
        c.speed();
        b.speed();
    }
}
