public class account{
    private int balance = 2000;

    public void deposit(int amount){
        balance = balance + amount;
        System.out.println("Balance is:"+balance);
    }

    public void withdraw(int amount){
        if(balance>0){
            balance = balance - amount;
            System.out.println("New balance:"+balance);

        }
        else{
            System.out.println("Invalid money");
        }
    }

    public static void main(String[] args){
        account a = new account();
        System.out.println("Deposited money:"+a.deposit(2000));
        System.out.println("Withdrawn money:"+a.withdraw(1000));
    }
}
