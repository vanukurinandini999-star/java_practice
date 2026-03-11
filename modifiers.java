public class modifiers{
    public int a = 100;
    private String n = "nandu";
    protected int b = 20;

    void show(){
        System.out.println("Publlic:"+a);
        System.out.println("Private:"+n);
        System.out.println("protected:"+b);
    }

    public static void main(String[] args){
        modifiers m = new modifiers();
        m.show();
    }

}
