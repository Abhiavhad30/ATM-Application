package ATMApplication;
import java.util.Scanner;
public class ATM {

    double balance=1000;
    double amount;

    Scanner sc = new Scanner(System.in);

    public void withdraw(){

        System.out.println("ENTER HOW MANY AMOUNT DO YOU WANT TO WITHDRAW....");
        amount = sc.nextDouble();
        if(amount>balance){
            System.out.println("PLEASE ENTER VALID AMOUNT");
        }
        else {
            balance = balance - amount;
            System.out.println("AMOUNT WITHDRAW SUCCESSFULLY!!");
        }

    }
    public void deposit(){
        System.out.println("HOW MUCH AMOUNT DO YOU WANT TO DEPOSIT...");
        amount = sc.nextDouble();
        if(amount<0){
            System.out.println("ENTER VALID AMOUNT!!!");
        }else {
            balance = balance + amount;
            System.out.println("AMOUNT DEPOSITED SUCCESSFULLY...");
            System.out.println("NEW UPDATED BALANCE IS: "+balance);
        }


    }
    public void checkBalance(){
        System.out.println("YOUR ACCOUNT BALANCE IS: "+balance);

    }
    public void exit(){
        System.out.println("---------------THANK YOU FOR CHOOSING US---------------");
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("---------------VISIT AGAIN---------------");


    }



}
class Main{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int c=0;
        int ch;

        ATM atm = new ATM();

        do {
            System.out.println("1.WITHDRAW                            2.DEPOSIT");
            System.out.println("3.CHECK BALANCE                       4.EXIT");
            System.out.println("---------------ENTER YOUR CHOICE---------------");
            ch=sc.nextInt();

            switch (ch){
                case 1:atm.withdraw();
                    break;

                case 2:atm.deposit();
                    break;

                case 3:atm.checkBalance();
                    break;

                case 4:atm.exit();
                    break;

                default:
                    System.out.println("!!!!PLEASE ENTER VALID CHOICE!!!!");
            }
            System.out.println("DO YOU WANT TO CONTINUE?PRESS 1");
             //ch=sc.nextInt();

        }while (ch!=4);







    }
}
