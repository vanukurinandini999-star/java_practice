interface Animal{
    void sound();
void eat();
}
class Dog implements Animal{
    public void sound(){
        System.out.println("Dog sounds");
    }
        public void eat(){
            System.out.println("Dog eats food");
        }
        }

    class Cat implements Animal{
        public void sound(){
            System.out.println("Cat:meow meow");
        }
        public void eat(){
            System.out.println("Cat eats");
        }
    }
    class main{
        public static void main(String[] args){
            Animal d=new Dog();
            Animal c=new Cat();
            d.sound();
            d.eat();
            c.sound();
            c.eat();
        }
    }
        
    