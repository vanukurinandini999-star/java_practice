public class laptop{
  String brand;
  int ram;
  int price;
  laptop(String b, int r, int p){
  brand = b;
  ram = r;
  price = p;
  }
   void updateprice(){
  double newprice = price + (price*10/100);
 
 System.out.println("Laptop brand:"+brand+ " "+"RAM:"+ram+" "+"OLD price"+price+" "+"New price"+newprice);
 }
 public static void main(String[] args){
     laptop l = new laptop("Lenovo",8,45000);
     l.updateprice();
  }
}
 