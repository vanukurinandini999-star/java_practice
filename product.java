public class product{
    int productid;
    String name;
    int price;
    product(int id,String n,int p){
        productid = id;
        name = n;
        price = p;
    }
    public void discount(int percent){
        int newprice = price-(price*percent/100);
        System.out.println("Product ID is:"+productid+" "+"Name is:"+name+" "+"Old price is:"+price+" "+"New price is:"+newprice);
    }
    public static void main(String[] args){
        product p = new product(12,"Plum",100);
        p.discount(10);
    }
}

   