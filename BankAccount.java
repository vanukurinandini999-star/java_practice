public class BankAccount {
    int Accountnumber ;
    double balance;
   BankAccount (int acc, double bal ){
   Accountnumber  = acc;
   balance = bal;
   }
  public void deposit(double amount){
  balance = balance+ amount ;
 System.out.println("Deposited money:"+amount);
 System.out.println("balance is:"+balance);
  }
 public void withdraw(double amount){
 if(balance>0){
 balance = balance - amount;
System. out. println ("With drawn money:"+amount);
System. out. println ("New balance:"+balance);
}
 else{
 System.out.println("Money is insufficient");
}
}
public static void main(String[] args){
 BankAccount b = new BankAccount(123,2000);
 b.deposit(5000);
 b.withdraw(100);
  }
}
