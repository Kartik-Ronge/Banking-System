class account{
    String accNo;
    int balance;
    account(String ac, int b){
        this.accNo = ac;
        this.balance = b;
    }
    void deposit(int amount){
        balance += amount;
        System.out.println("Deposited "+amount +", Current balance :"+balance);
    }
    void display(){
        System.out.println("Account no: "+accNo);
        System.out.println("Balacne:"+balance);
    }
}
class savingsAccount extends account{
    double interestRate = 5.0;
    savingsAccount(String accNo, int balance){
        super(accNo, balance);
    }
    void addInterest(){
        double interset = (balance*interestRate)/100;
        balance+=interset;
        System.out.println("Interset added:"+interset+",New balance:"+balance);
    }
}
class currentAccount extends account{
    int diductionFee = 100;
    currentAccount(String accNo, int balance){
        super(accNo,balance);
    }
    void diductFee(){
        balance -=diductionFee;
        System.out.println("Service fee diducted:"+diductionFee+", New balance :"+balance);
    }
}
public class BankSystem {
    public static void main(String[] args) {
        savingsAccount sa = new savingsAccount("124bt11712",500);
        currentAccount ca = new currentAccount("123bt18281",1000);

        System.out.println("____Saving account____");
        sa.display();
        sa.addInterest();
        sa.deposit(4500);

        System.out.println("____Current account____");
        ca.display();
        ca.deposit(1000);
        ca.diductFee();
    }
}
