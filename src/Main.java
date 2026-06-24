import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args){
        ArrayList Statements = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        Double balance = 900.32;
        char currrency = 'R';
       boolean isLoggedin = true;

        System.out.println("**********");

        System.out.println("Welcome to AFRIBAK");

        System.out.println("**********");

        System.out.println("Enter PIN: ");
              int pin = scanner.nextInt();

              if (pin == 9090) {
                  System.out.println("PIN correct.Access granted");
                  System.out.println("**********");

                  while (isLoggedin) {
                      System.out.println("***Menu***");

                      System.out.println("1.Check Balance");
                      System.out.println("2.Withdraw");
                      System.out.println("3.Send Cash");
                      System.out.println("4.Deposit");
                      System.out.println("5.Exit");
                      int menu = scanner.nextInt();

                      switch (menu) {
                          case 1:
                              System.out.println("Your balance is: " + currrency + balance);
                              break;

                          case 2:
                              System.out.println("How much would you like to withdraw");
                              double withdraw = scanner.nextDouble();

                              if (balance < withdraw) {
                                  System.out.println("Insufficient funds");
                              } else {
                                  balance -= withdraw;
                                  System.out.println("R" + withdraw + " has been withdrawn from account");
                                  System.out.println("New balance: " + "R" + balance);
                              }
                              break;

                          case 3:
                              System.out.println("How much would you like to send");
                              double send = scanner.nextDouble();

                              if (balance < send) {
                                  System.out.println("Insufficient funds");
                              } else {
                                  balance -= send;
                                  System.out.println("R" + send + " has been withdrawn from account");
                                  System.out.println("New balance: " + "R" + balance);
                              }
                              break;

                          case 4:
                              System.out.println("How much would you like to deposit");
                              Double deposit = scanner.nextDouble();
                              balance += deposit;
                              System.out.println(deposit + " has been deposited in your account");
                              System.out.println("New balance " + balance);
                              break;

                                  case 5:
                                      System.out.println("Logging out...Goodbye ");
                                      isLoggedin = false;
                                      break;

                                  default:
                                      System.out.println("Invalid option");

                              }


                      }


                  }else{
                      System.out.println("Incorrect PIN.Access denied");
                  }
              }
    }

