public class personn{
    private String name;
    private int age;

    public void setname(String n){
       name = n;
    }

    public void setage(int a){
        age = a;
    }

    public String getname(){
        return name;
    }

    public int getage(){
        return age;
    }

   

    

    public static void main(String[] arga){
        personn p = new personn();
        p.setname("Nandini");
        p.setage(19);

        System.out.println("Name is:"+p.getname());
        System.out.println("Age is:"+p.getage());

    }
}
        
  
