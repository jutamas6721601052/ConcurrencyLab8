public class BankAccount {
    private int balance=0;
    public synchronized void deposit(int amount){
           balance+=amount;
    }
    public synchronized void withdraw(int amount){
           if(amount<=getBalance())
            balance-=amount;   
    }
    public int getBalance(){
          return this.balance;
    }
}

