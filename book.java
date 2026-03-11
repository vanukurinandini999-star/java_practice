public class book{
    String title;
    String author;
    int price;

    book(String t,String a,int p){
        title = t;
        author = a;
        price = p;
    }
     void show(){
        System.out.println("BOOK Title is:"+title);
        System.out.println("Book author is:"+author);
        System.out.println("Book price is:"+price);
     }


    public static void main(String[] args){
        book b1 = new book("Java","James",300);
        book b2 = new book("Python","Guido",400);
        book b3 = new book("C++","Bjarne",500);
        book b4 = new book("DSA","Mark",600);
        book b5 = new book("OS","Abraham",650);
    

        b1.show();
        b2.show();
        b3.show();
        b4.show();
        b5.show();

      if(b1.price>b2.price & b1.price>b3.price & b1.price>b4.price &b1.price>b5.price){
          System.out.println("Highest price book is b1");
      }
      else if(b2.price>b1.price & b2.price>b3.price & b2.price>b4.price &b2.price>b5.price){
        System.out.println("Highest price book is b2");
      }
      else if(b3.price>b1.price & b3.price>b2.price & b3.price>b4.price &b3.price>b5.price){
        System.out.println("Highest price book is b3");
      }
      else if(b4.price>b1.price & b4.price>b2.price & b4.price>b3.price &b4.price>b5.price){
        System.out.println("Highest price book is b4");
      }
      else {
       System.out.println ("Highest price book is b5");
      }
    }
}


     




   