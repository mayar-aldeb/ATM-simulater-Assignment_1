import java.util.Scanner;


void main() {
    Scanner s =new Scanner(System.in);

    int PIN=1234;
    int i =1;
    boolean flag=false;
    System.out.print("enter your PIN : ");
    int user_PIN= s.nextInt();

    while (i<3){
        if(user_PIN==PIN){
            flag=true;
            System.out.println("---------Successful Login----------- ");
            break;
        }
        i++;
        System.out.print("invalid PIN try again : ");
        user_PIN= s.nextInt();
    }

    if(!flag){
        System.out.println("Your account has been locked.");
       return;
    }
    double Balance= 2500.75;
    int choise;
    int totalDeposit=0,totalWithdraw=0;
    do {
        System.out.println("========= ATM =========");
        System.out.println("1. Check Balance.\n" + "2. Deposit.\n" + "3. Withdraw.\n" + "4. Show Account Status.\n" + "5. Exit." );
        System.out.println("=======================");
        choise= s.nextInt();
        switch (choise){
            case 1:
                System.out.println("your current balance = "+Balance);
                break;
            case 2:
                System.out.print(" enter the deposit amount : ");
                double deposit= s.nextDouble();
                if(deposit<=0){
                    System.out.println("Invalid amount.");
                }
                else {
                    totalDeposit++;
                    Balance+=deposit;
                    System.out.println("your current balance = "+Balance);
                }
                break;
            case 3:
                System.out.print(" enter the amount : ");
                double Withdraw= s.nextDouble();
                if (Withdraw<0||Withdraw>Balance){
                    System.out.println("Insufficient balance.");
                }
                else if(Withdraw==0)
                    System.out.println("Transaction cancelled.");
                else {
                    totalWithdraw++;
                    Balance-=Withdraw;
                    if(Balance==0)
                        System.out.println("Warning: Your account is empty.");
                    else
                        System.out.println("your current balance = "+Balance);
                }
                break;
            case 4:
                if(Balance >= 5000)
                    System.out.println("VIP Customer.");
                else if(Balance>=1000)
                    System.out.println("Regular Customer.");
                else
                    System.out.println("Low Balance. ");
                break;
            case 5:
                System.out.println("you had "+totalDeposit+" successful Deposit and "+totalWithdraw+" successful Withdraw. ");
                System.out.println("Thank you for using our ATM. ");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }while (choise!=5);



}
