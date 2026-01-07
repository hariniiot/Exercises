class bankaccount{
private int accountnumber;
private double balance;

void setAccount(int acc,double bal){
accountnumber=acc;
balance=bal;
}

public void deposit(double amount){
if(amount>0)
balance=balance+amount;
}

public void withdraw(double amount){
if(amount<=balance)
balance=balance-amount;
else
System.out.println("Insufficient balance");
}

public double getBalance(){
return balance;
}

public static void main(String[] args){
bankaccount b=new bankaccount();
b.setAccount(12345,5000);

b.deposit(2000);
b.withdraw(1500);

System.out.println("Balance:"+b.getBalance());
}
}
