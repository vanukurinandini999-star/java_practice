interface Calculator{
    int add(int a,int b);
    int sub(int a,int b);
}
class Basiccalculator implements Calculator{
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }
}
class cal{
    public static void main(String[] args){
        Calculator c=new Basiccalculator();
       System.out.println("Add:"+ c.add(10,5));
       System.out.println("Subtract:"+c.sub(10,5));
    }
}
    