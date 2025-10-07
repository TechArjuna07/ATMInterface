package project;
import java.util.Scanner;

//ATM operations handled here
class ATMInterface {

 String name;
 String userName;
 String password;
 String accountNo;
 float balance = 10000f;
 int transactions = 0;
 String transactionHistory = "";

 Scanner sc = new Scanner(System.in); // Initialize once

 // Method to register user
 public void register() {
     System.out.println("\nEnter your Name: ");
     this.name = sc.nextLine();
     System.out.println("\nEnter your Username: ");
     this.userName = sc.nextLine();
     System.out.println("\nEnter your Password: ");
     this.password = sc.nextLine();
     System.out.println("\nEnter your Account Number: ");
     this.accountNo = sc.nextLine();
     System.out.println("\nRegistration Successful. Please log in to your Bank Account");
 }

 // Method to handle login
 public boolean login() {
     boolean isLogin = false;
     while (!isLogin) {
         System.out.println("\nEnter your Username: ");
         String Username = sc.nextLine();
         if (Username.equals(userName)) {
             while (!isLogin) {
                 System.out.println("\nEnter your Password: ");
                 String Password = sc.nextLine();
                 if (Password.equals(password)) {
                     System.out.println("\nLogin Successful");
                     isLogin = true;
                 } else {
                     System.out.println("\nIncorrect Password");
                 }
             }
         } else {
             System.out.println("\nUsername not found");
         }
     }
     return isLogin;
 }

 // Method to withdraw money
 public void withdraw() {
     System.out.println("\nEnter Amount to Withdraw: ");
     float amount = takeFloatInput();
     if (balance >= amount) {
         transactions++;
         balance -= amount;
         System.out.println("\nWithdrawal Successful.");
         String str = amount + " Rs Withdrawn\n";
         transactionHistory = transactionHistory.concat(str);
     } else {
         System.out.println("\nInsufficient Balance.");
     }
 }

 // Method to deposit money
 public void deposit() {
     System.out.println("\nEnter Amount to Deposit: ");
     float amount = takeFloatInput();
     if (amount <= 10000f) {
         transactions++;
         balance += amount;
         System.out.println("\nDeposit Successful.");
         String str = amount + " Rs Deposited\n";
         transactionHistory = transactionHistory.concat(str);
     } else {
         System.out.println("\nSorry, the limit is 10000.");
     }
 }

 // Method to transfer money
 public void transfer() {
     System.out.println("\nEnter Recipient's Name: ");
     String recipient = sc.nextLine();
     System.out.println("\nEnter Amount to Transfer: ");
     float amount = takeFloatInput();
     if (balance >= amount) {
         if (amount <= 50000f) {
             transactions++;
             balance -= amount;
             System.out.println("\nSuccessfully Transferred to " + recipient);
             String str = amount + " Rs Transferred to " + recipient + "\n";
             transactionHistory = transactionHistory.concat(str);
         } else {
             System.out.println("\nSorry, the limit is 50000.");
         }
     } else {
         System.out.println("\nInsufficient Balance.");
     }
 }

 // Method to check balance
 public void checkBalance() {
     System.out.println("\nYour Balance is: " + balance + " Rs");
 }

 // Method to view transaction history
 public void transHistory() {
     if (transactions == 0) {
         System.out.println("\nNo Transactions have occurred.");
     } else {
         System.out.println("\nTransaction History:\n" + transactionHistory);
     }
 }

 // Helper method to take float input
 private float takeFloatInput() {
     float amount = 0f;
     try {
         amount = sc.nextFloat();
     } catch (Exception e) {
         System.out.println("Please enter a valid amount.");
         sc.next(); // Clear invalid input
     }
     return amount;
 }

 // Close the scanner when no longer needed
 public void closeScanner() {
     sc.close();
 }
}

//ATM control and entry point here
class ATM {

 // Method to take integer input with limit validation
 public static int takeIntegerInput(int limit) {
     int input = 0;
     boolean flag = false;

     while (!flag) {
         try {
             Scanner sc = new Scanner(System.in);
             input = sc.nextInt();
             flag = true;

             if (flag && (input > limit || input < 1)) {
                 System.out.println("Choose a number between 1 and " + limit);
                 flag = false;
             }
         } catch (Exception e) {
             System.out.println("Enter only an integer value.");
         }
     }
     return input;
 }

 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("\n******************** WELCOME TO GOVARDHAN ATM INTERFACE ********************");
     System.out.println("\n1. Register \n2. Exit");
     System.out.println("Choose an option: ");
     int choice = takeIntegerInput(2);

     if (choice == 1) {
         ATMInterface atm = new ATMInterface();
         atm.register();
         while (true) {
             System.out.println("\n1. Login \n2. Exit");
             System.out.println("Enter your choice: ");
             int ch = takeIntegerInput(2);
             if (ch == 1) {
                 if (atm.login()) {
                     System.out.println("\n******************** WELCOME BACK " + atm.name + " ********************");
                     boolean isFinished = false;
                     while (!isFinished) {
                         System.out.println(
                                 "\n1. Withdraw \n2. Deposit \n3. Transfer \n4. Check Balance \n5. Transaction History \n6. Exit");
                         System.out.println("Enter your choice: ");
                         int c = takeIntegerInput(6);
                         switch (c) {
                             case 1:
                                 atm.withdraw();
                                 break;
                             case 2:
                                 atm.deposit();
                                 break;
                             case 3:
                                 atm.transfer();
                                 break;
                             case 4:
                                 atm.checkBalance();
                                 break;
                             case 5:
                                 atm.transHistory();
                                 break;
                             case 6:
                                 isFinished = true;
                                 break;
                             default:
                                 System.out.println("Invalid choice");
                                 System.out.println("this is the set of importnat s in that case use used for lupp in this atom");
                                 System.out.println("and this is the set of instruction snd block of code ");
                                 System.out.println("");
                                      
                         }
                     }
                 }
             } else {
                 System.exit(0);
             }
         }
     } else {
         System.exit(0);
     }
     sc.close(); // Closing the Scanner after use
 }
}

