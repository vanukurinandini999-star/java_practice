public class person{
    String name;
    int age;

    person(String s,int a){
        name = s;
        age = a;
    }

    void show(){
        System.out.println("Person name is:"+name+" " +"Person age is:"+age);
    }
    
    public static void main(String[] args){
        person p = new person("Nandini",19);
        p.show();
    }
}

   