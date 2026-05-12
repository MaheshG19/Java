class BankAcccount{
    private int balance=5000;

    public synchronized void deposit(int amount){
        balance+=amount;
        System.out.println("Current Balance: "+balance);
        System.out.println("Depoist: "+amount);

    }

    public synchronized void withdraw(int amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("Current Balance: "+balance);
            System.out.println("Withdraw: "+amount);
        }else{
            System.out.println("Insufficient Balance");
            System.out.println("Current Balance: "+balance);
        }
    }

    public void display(){
        System.out.println("Final Balance: "+balance);
    }
}

class DepositThread extends Thread{
    BankAcccount account;

    DepositThread(BankAcccount account){
        this.account=account;
    }

    public void run(){
        account.deposit(2000);
    }
}

class  WithdrawThread extends Thread{
    BankAcccount account;

    WithdrawThread(BankAcccount account){
        this.account=account;
    }

    public void run(){
        account.withdraw(3000);
    }
}

public class BankSynchronization {
    public static void main(String[] args) {
        BankAcccount account = new BankAcccount();

        DepositThread d1 = new DepositThread(account);
        WithdrawThread w1 = new WithdrawThread(account);

        d1.start();
        w1.start();

        try {
            d1.join();
            w1.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        account.display();
    }
}