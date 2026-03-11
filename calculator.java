public class calculator{
    int add(int a,int b){
        return a+b;
    }
    int sub(int a,int b){
        return a-b;
    }
    double mul(double a,double b){
        return a*b;
    }
    double div(double a,double b){
        return a/b;
    }
    public static void main(String[] args){
        calculator c = new calculator();
        System.out.println("Addition is:"+c.add(2,5));
        System.out.println("Subtraction is:"+c.sub(2,5));
        System.out.println("Multiplication  is:"+c.mul(2,5));
        System.out.println("Division is:"+c.div(2,5));
    }
}

        
    