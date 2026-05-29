import java.util.Scanner;

public class ATMProject {
    static int balance = 5000;
    static  Scanner sc = new Scanner(System.in);
    
    
    public static void main(String[] args) {
        
        while (true) { 
            selection();
           
            System.out.println("Enter your Selection = ");
            int num = sc.nextInt();
            switch(num){

                case 1 -> checkBalance();

                case 2 -> withdraw();

                case 3 -> deposit();

                case 4 -> {
                    exit();
                    return;
                }
                default -> stop();
            }
        }
        

    }
    static void selection() {
        System.out.println("     "+"Welcome To BDCC Bank, Belagavi");
        System.out.println("1) Check Balance");
        System.out.println("2) Deposit Money");
        System.out.println("3) Withdraw Money");
        System.out.println("4) Exit");        
    }

   
    static void checkBalance(){
        System.out.println("Balance amount is = "+ balance);
        System.out.println();
    }
    static void withdraw(){
        System.out.println("Please Enter An Amount to withdraw = ");
        int amount = sc.nextInt();
        if(amount > balance){
            System.out.println("Insufficient Balance, Available Balance is = "+ balance);
        }else if(amount<=0){
            System.out.println("Invalid Amount Entered");
        }else{
            balance -= amount;
            System.out.println("Available Balance is = "+ balance);
        }   
        System.out.println();
    }
    static void deposit(){
        System.out.println("Please Enter An Amount to deposit = ");
        int amount = sc.nextInt();
        if(amount<=0){
            System.out.println("Invalid Amount Entered");
        }else{
            balance += amount;
            System.out.println("Available balance is = " + balance);
            System.out.println();

        }
        
    }
    static void exit(){
        System.out.print("Thanks for visiting Have a Good Day");
        System.out.println();
    }
    static void stop(){
         System.out.print("Invalid Selection");
         System.out.println();

    }
        
}
