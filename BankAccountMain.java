class BankAccount {
int accountNumber;
double balance;

BankAccount() {
accountNumber = 0;
balance = 0;
}

BankAccount(int accNo, double initialBalance) {
accountNumber = accNo;
balance = initialBalance;
}

void deposit(double amount) {
balance = balance + amount;
}

void withdraw(double amount) {
if (amount <= balance) {
balance = balance - amount;
}
}

void displayAccount() {
System.out.println("Account Number: " + accountNumber);
System.out.println("Balance: " + balance);
}
}

class BankAccountMain {
public static void main(String[] args) {
BankAccount acc1 = new BankAccount();
BankAccount acc2 = new BankAccount(2002, 10000);

acc1.displayAccount();
acc2.displayAccount();
}
}
