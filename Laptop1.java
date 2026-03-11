class Laptop1{
    String brand;
    int price;
     Laptop1(String b,int p){
        brand = b;
        price = p;
     }

     void display(){
        System.out.println("Laptop brand is:"+brand+" "+"Laptop price is:"+price);
     }

     public static void main(String[] args){
        Laptop1 l = new Laptop1("Dell",750000);
        l.display();
     }
    }
    

    
     