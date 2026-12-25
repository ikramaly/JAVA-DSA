package JavaRivision;

public class Oops {
    private String AccountHolder;
    private  int balance;

    Oops(String name, int balance){
        this.AccountHolder = name;
        this.balance = balance;
    }
    public int getBalance(){
        return balance;
    }
    public static void main(String[] args) {
        Oops o1 = new Oops("Ikram",2000);
    }
}
