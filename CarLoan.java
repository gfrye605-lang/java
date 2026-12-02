// Simple Car Loan Payment Calculator
// By: Garrett

public class CarLoan {
  public static void main(String[] args) {
    // Vars
    int carLoan = 10000; // Dollars
    int loanLength = 3; // Years
    int interestRate = 5; // Percent
    int downPayment = 2000; // Dollars

    // Logic
    if (loanLength <= 0 || interestRate <= 0){
      System.out.println("Error! You must take out a valid car loan.");
    } else if (downPayment >= carLoan) {
      System.out.println("The car can be paid in full.");
    } else {
      int remainingBalance = carLoan - downPayment; // Deducts down payment from loan
      int months = loanLength * 12; // Converts from years to months
      int monthlyBalance = remainingBalance / months; // This is without intrest
      int interest = monthlyBalance * interestRate / 100; // Intrest
      int monthlyPayment = monthlyBalance + interest; // Final monthly sum

      System.out.println("Your monthly car payment is: $" + monthlyPayment); // Display sum
    }
  }
}