public class BankAccountDemo{
    public static void main(String[] args){

        BankAccount BA1 = new BankAccount("Alice",123456 , 16548.5 ,100 ,400 );
        BankAccount BA2 = new BankAccount("Bob",654321 , 7945.2 ,500 ,1000 );
        BankAccount BA3 = new BankAccount("Bobo",142536 , 10000000.00 ,7000 ,20000 );
        
        BA1.displayInfo();
        System.out.println("..........................");
        BA2.displayInfo();
        System.out.println("..........................");
        BA3.displayInfo();
    }
}