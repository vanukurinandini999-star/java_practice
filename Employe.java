public class Employe{
    int id;
    String name;
    Employe(){
        id = 1;
        name = "Nadini";
    }

    Employe(int i,String n){
        id = i;
        name = n;
    }

    void show(){
        System.out.println("Name is:"+name+" "+"Id is:"+id);
    }

    public static void main(String[] args){
        Employe e1 = new Employe();
        Employe e2 = new Employe(2,"Satish");
        e1.show();
        e2.show();
    }
}

