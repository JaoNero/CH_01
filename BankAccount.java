class BankAccount{
    private String accountName;
    private int accountNumber;
    private double balance;
    private double cashDeposit;
    private double cashWithdraw;

    public BankAccount(String accountName, int accountNumber, double balance, double cashDeposit, double cashWithdraw){
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.cashDeposit = cashDeposit;
        this.cashWithdraw = cashWithdraw;
    }
    double deposit(){
        double getbalance = balance + cashDeposit;
        return getbalance;
    }
    double withdraw(){
        double getbalance = deposit() - cashWithdraw;
        return getbalance;
    }

        void displayInfo(){
            System.out.println("Name: " + accountName);
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Balance: " + balance);
            System.out.println("Deposit: " +  cashDeposit + " Balance: " + deposit());
            System.out.println("Withdraw: " + cashWithdraw + " Balance: " + withdraw());
            System.out.println("Balance: " + withdraw());
        }
    }
