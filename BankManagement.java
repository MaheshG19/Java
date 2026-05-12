class BankAccount{
    private String AccountHolder;
    private int AccountNumber;
    protected double balance;

    public  BankAccount(String AccountHolder,int AccountNumber, double balance){
        this.AccountHolder=AccountHolder;
        this.AccountNumber=AccountNumber;
        this.balance=balance;
    }

    public String getAccountHolder(){
        return AccountHolder;
    }
    public int getAccountNumber(){
        return AccountNumber;
    }

    public void deposit(double amount){
        balance+=amount;
        System.out.println("Deposited: "+amount);
    }

    public void withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("Withdrawn: "+amount);
        }else{
            System.out.println("Insufficient Balance");
        }
    }

    public void display(){
        System.out.println("Account Holder Name: "+AccountHolder);
        System.out.println("Account Number: "+AccountNumber);
        System.out.println("Balance: "+balance);
    }
}

class Savings extends BankAccount{
    private double InterestRate;

    public Savings(String AccountHolder,int AccountNumber,double balance, double InterestRate){
        super(AccountHolder,AccountNumber,balance);
        this.InterestRate=InterestRate;
    }

    public void addInterestRate(){
        double Interest=balance*InterestRate/100;
        balance+=Interest;
        System.out.println("Interest Added: "+Interest);

    }

    @Override
    public void display(){
        super.display();
        System.out.println("Interest Rate: "+InterestRate+"%");
    }
}
class Current extends BankAccount{
    private double overdraft;

    public Current(String AccountHolder,int AccountNumber, double balance, double overdraft){
        super(AccountHolder,AccountNumber,balance);
        this.overdraft=overdraft;
    }
    @Override
    public void withdraw(double amount){
        if (amount<=(balance+overdraft)){
            balance-=amount;
            System.out.println("Withdrawn: "+amount);
        }else{
            System.out.println("Overdraft Limit exceed!");
        }
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Overdraft Limit: "+overdraft);
    }
}

public class BankManagement {

    public static void main(String[] args){
        BankAccount acc1=new Savings("Mahesh",123456,5000,5);
        BankAccount acc2=new Current("Rakshita",67890,7000,3000);

        acc1.deposit(3000);
        acc1.withdraw(2000);
        acc1.display();

        Savings s=(Savings) acc1;
        s.addInterestRate();
        s.display();

        acc2.deposit(1000);
        acc2.withdraw(5000);
        acc2.display();

    }
}
