import java.util.Scanner;
import java.util.ArrayList;

class Ewallet{
    ArrayList<Double> transactions;

    Ewallet(){
        transactions=new ArrayList<>();
    }

    void addTransaction(double amount){
        transactions.add(amount);
    }
    double getTotalSpent(){
        double total=0;
        for(double amount : transactions){
            total += amount;
        }
        return total;
    }

    double getLargestTransaction(){
        if(transactions.isEmpty())return 0;

    double max=transactions.get(0);
    for(double amount:transactions){
        if(amount>max){
            max=amount;
        }
    }
    return max;
    }

    void printAllTransactions(){
        System.out.println("All Transactions:-");
        for(double amount: transactions){
            System.out.println("$"+amount);
        }
    }

    void printAboveThreshold(double threshold){
        System.out.println("Transactions above $"+ threshold +":-");
        for(double amount:transactions){
            if(amount>threshold){
                System.out.println("$"+ amount);
            }
        }
    }

    void refundLastTransaction(){
        if(!transactions.isEmpty()){
            double removed=transactions.remove(transactions.size()-1);
            System.out.println("Refunded last transaction of $" + removed);
        }
        else{
            System.out.println("No Transaction available for refund");

        }
        printAllTransactions();
    }

    public static void main(String[] args) {
        Ewallet wallet =new Ewallet();

        wallet.addTransaction(500);
        wallet.addTransaction(200);
        wallet.addTransaction(30000);
        wallet.addTransaction(3829389);
        wallet.addTransaction(32);
        wallet.addTransaction(834943);
        wallet.addTransaction(43);
        wallet.addTransaction(437);
        wallet.addTransaction(777777);
        wallet.addTransaction(01);

        wallet.printAllTransactions();
        System.out.println("\n Total spents: $" + wallet.getTotalSpent());
        System.out.println("Largest Transaction : "+ wallet.getLargestTransaction());

        wallet.printAboveThreshold(500);


        wallet.refundLastTransaction();
    }

}
