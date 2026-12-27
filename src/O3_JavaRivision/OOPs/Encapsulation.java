package O3_JavaRivision.OOPs;

public class Encapsulation {
    private String accountHolder;
    private double balance;

    Encapsulation(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    void showBalance(){
//        balance = 4000;
        System.out.println("Balance is : "+balance);
        System.out.println("Balance is : "+balance);
    }
}
