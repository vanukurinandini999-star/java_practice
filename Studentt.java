public class Studentt{
    String name;
    int age;

    Studentt(String name,int age){
        this.name = name;
        this.age = age;

    }

    void show(){
        System.out.println("Name of the student is:"+name+" "+"Age of student is:"+age);
    }

    public static void main(String[] args){
        Studentt s = new Studentt("Nandu",19);
        s.show();
    }
}

    