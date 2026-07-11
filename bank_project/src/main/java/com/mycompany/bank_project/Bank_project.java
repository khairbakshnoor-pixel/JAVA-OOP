/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.bank_project;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Bank_project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        admin admin = new admin();
        AccountRepository repo =new AccountRepository();
        TransactionRepository transactionRepo =new TransactionRepository();
        AccountService service =new AccountService();
        ReportGenerator reportGenerator =  new ReportGenerator();

        repo.setAccounts(FileManager.loadAccounts());
transactionRepo.setTransactions(FileManager.loadTransactions());

        System.out.println("===== ADMIN LOGIN =====");

        System.out.print("Username: ");

        String username =sc.nextLine();

        System.out.print("Password: ");

        String password =sc.nextLine();

        if(!admin.login(username,password)) {

            System.out.println("Invalid Login");
            return;
        }

        while(true) {

            try {

                System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
                System.out.println( "1. Create Account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer Money");
                System.out.println( "5. Search Account");
                System.out.println( "6. Delete Account");
                System.out.println("7. View All Accounts");
                System.out.println( "8. View All Transactions");
                System.out.println( "9. Transaction History By Account");
                System.out.println("10. Account Statement");
                System.out.println("11. Block Account");
                System.out.println("12. Unblock Account");
                System.out.println( "13. Bank Statistics");
                System.out.println("14. Save & Exit");
                System.out.print("\nEnter Choice: ");
                
                int choice =
                        sc.nextInt();
                switch(choice) {

                    case 1:
                        System.out.print(
                                "Account Number: ");
                        int accNo = sc.nextInt();
                        if(repo.exists(accNo)) {
                            System.out.println(
                                    "Account Already Exists");
                            break;
                        }
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name =sc.nextLine();
                        System.out.print("Phone: ");
                        String phone =sc.nextLine();
                        System.out.print("Address: ");
                        String address =sc.nextLine();
                        System.out.print("4 Digit PIN: ");
                        int pin = sc.nextInt();
                        System.out.print( "Initial Balance: ");

                        double balance =sc.nextDouble();

                        if(balance < 0) {

                            System.out.println("Invalid Balance");

                            break;
                        }

                        System.out.println( "1. Savings Account");

                        System.out.println("2. Current Account");

                        int type =sc.nextInt();

                        Account account;

                        if(type == 1) {

                            account =new SavingsAccount(accNo,name,  phone,address,  pin, balance);

                        } else {

                            account = new CurrentAccount(accNo, name,phone, address,pin, balance);
                        }

                        repo.addAccount( account);

                        System.out.println("Account Created");

                        break;
case 2:

    System.out.print("Account Number: ");

    accNo = sc.nextInt();

    Account depAcc =
            repo.searchAccount(accNo);

    if(depAcc == null) {

        System.out.println(
                "Account Not Found");

        break;
    }

    if(depAcc.getStatus()
            .equals("BLOCKED")) {

        System.out.println(
                "Account Blocked");

        break;
    }

    System.out.print(
            "Enter PIN: ");

    pin = sc.nextInt();

    if(!service.verifyPin(
            depAcc,
            pin)) {

        System.out.println(
                "Incorrect PIN");

        break;
    }

    System.out.print(
            "Amount: ");

    double depositAmount =
            sc.nextDouble();

    depAcc.deposit(
            depositAmount);

    transactionRepo.addTransaction(
            new Transaction(
                    accNo,
                    "Deposit",
                    depositAmount));

    FileManager.saveAccounts(
            repo.getAllAccounts());

    FileManager.saveTransactions(
            transactionRepo.getTransactions());

    System.out.println(
            "Deposit Successful");

    break;
    case 3:

    System.out.print(
            "Account Number: ");

    accNo = sc.nextInt();

    Account withdrawAcc =
            repo.searchAccount(accNo);

    if(withdrawAcc == null) {

        System.out.println(
                "Account Not Found");

        break;
    }

    if(withdrawAcc.getStatus()
            .equals("BLOCKED")) {

        System.out.println(
                "Account Blocked");

        break;
    }

    System.out.print(
            "Enter PIN: ");

    pin = sc.nextInt();

    if(!service.verifyPin(
            withdrawAcc,
            pin)) {

        System.out.println(
                "Incorrect PIN");

        break;
    }

    System.out.print(
            "Amount: ");

    double withdrawAmount =
            sc.nextDouble();

    if(withdrawAcc.withdraw(
            withdrawAmount)) {

        transactionRepo.addTransaction(
                new Transaction(
                        accNo,
                        "Withdraw",
                        withdrawAmount));

        FileManager.saveAccounts(
                repo.getAllAccounts());

        FileManager.saveTransactions(
                transactionRepo.getTransactions());

        System.out.println(
                "Withdrawal Successful");

    } else {

        System.out.println(
                "Insufficient Balance");
    }

    break;
                 case 4:

    System.out.print(
            "Sender Account: ");

    int sender = sc.nextInt();

    System.out.print(
            "Receiver Account: ");

    int receiver = sc.nextInt();

    Account senderAcc =
            repo.searchAccount(sender);

    Account receiverAcc =
            repo.searchAccount(receiver);

    if(senderAcc == null ||
            receiverAcc == null) {

        System.out.println(
                "Account Not Found");

        break;
    }

    System.out.print(
            "Enter Sender PIN: ");

    pin = sc.nextInt();

    if(!service.verifyPin(
            senderAcc,
            pin)) {

        System.out.println(
                "Incorrect PIN");

        break;
    }

    System.out.print(
            "Amount: ");

    double transferAmount =
            sc.nextDouble();

    if(service.transfer(
            senderAcc,
            receiverAcc,
            transferAmount)) {

        transactionRepo.addTransaction(
                new Transaction(
                        sender,
                        "Transfer Sent",
                        transferAmount));

        transactionRepo.addTransaction(
                new Transaction(
                        receiver,
                        "Transfer Received",
                        transferAmount));

        FileManager.saveAccounts(
                repo.getAllAccounts());

        FileManager.saveTransactions(
                transactionRepo.getTransactions());

        System.out.println(
                "Transfer Successful");

    } else {

        System.out.println(
                "Transfer Failed");
    }

    break;

                    case 5:
                        System.out.print(
                                "Account Number: ");
                        accNo =  sc.nextInt();

                        Account found =
                                repo.searchAccount(
                                        accNo);

                        if(found != null) {

                            found.display();

                        } else {

                            System.out.println("Account Not Found");
                        }

                        break;

                    case 6:

                        System.out.print( "Account Number: ");

                        accNo = sc.nextInt();

                        if(repo.deleteAccount( accNo)) {
                            System.out.println( "Account Deleted");
                            if(repo.deleteAccount(accNo)) {
                              FileManager.saveAccounts( repo.getAllAccounts());

                               System.out.println( "Account Deleted");
}
                        } else {
                            System.out.println( "Account Not Found");
                        }
                        break;
                    case 7:
                        for(Account acc :
                                repo.getAllAccounts()) {
                            acc.display();
                        }

                        break;
                    case 8:
                        transactionRepo .showAllTransactions();
                        break;

                    case 9:
                        System.out.print( "Account Number: ");
                        accNo =sc.nextInt();
                        transactionRepo.showTransactionsByAccount(  accNo);
                        break;
                    case 10:
                        System.out.print( "Account Number: ");
                        accNo = sc.nextInt();
                        Account statement = repo.searchAccount( accNo);
                        if(statement != null) {
                            statement.display();
                            System.out.println(
                                    "\nTransactions:");
                            transactionRepo.showTransactionsByAccount(accNo);
                        } else {

                            System.out.println(
                                    "Account Not Found");
                        }
                        break;
                    case 11:
                        System.out.print( "Account Number: ");
                        accNo = sc.nextInt();
                        Account blockAcc =repo.searchAccount( accNo);
                        if(blockAcc != null) {
                            blockAcc.blockAccount();
                            System.out.println("Account Blocked");
                            blockAcc.blockAccount();
                            FileManager.saveAccounts( repo.getAllAccounts());
                        }
                        break;
                    case 12:
                        System.out.print(
                                "Account Number: ");
                        accNo = sc.nextInt();

                        Account unblockAcc =repo.searchAccount(accNo);
                        if(unblockAcc != null) {
 unblockAcc.unblockAccount();
System.out.println("Account Activated");
                            unblockAcc.unblockAccount();
FileManager.saveAccounts(repo.getAllAccounts());
                        }
                        break;
                    case 13:
                        reportGenerator.showStatistics( repo.getAllAccounts());
                        break;
                    case 14:

                        FileManager.saveAccounts(repo.getAllAccounts());

                        System.out.println( "Data Saved");
                        FileManager.saveAccounts( repo.getAllAccounts());

FileManager.saveTransactions(transactionRepo.getTransactions());

                        System.out.println("Good Bye");
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice");
                }

            } catch(InputMismatchException e) {

                System.out.println( "Please Enter Correct Data Type");
                sc.nextLine();

            } catch(IllegalArgumentException e) {

                System.out.println(e.getMessage());
            } catch(Exception e) {
                System.out.println( "Unexpected Error");
            }
        }
    }

}