public class student{
     String name;
     int age;
     String course;
    student(String s, int a, String c){
    name = s;
    age = a;
    course = c;
    }

   public void display(){
   System.out.println("Name :"+ name +" "+ "Age:" + age +" "+ "Course:" + course);
   }
   public static void main(String[] args){
   student s1 = new student("nandini",19,"java");
   student s2 = new student("manasa",17,"python");
   student s3 = new student("satish",27,"c++");
   s1.display();
   s2.display();
   s3.display();
   }
}
   
   