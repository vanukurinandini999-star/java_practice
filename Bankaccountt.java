public class Bankaccountt{
    private int balance = 1000;

    public void deposit(int amount){
        balance = balance + amount;
    }

    public int getbalance(){
        return balance;
    }

    public static void main(String[] args){
        Bankaccountt b = new Bankaccountt();
        b.deposit(2000);
        System.out.println("Balance is:"+b.getbalance());
    }
}

  