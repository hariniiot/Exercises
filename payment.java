class payment {
void pay(double amount) {
System.out.println("Generic payment of " + amount);
}

public static void main(String[] args) {
payment p;

p = new CreditCardPayment();
p.pay(1500);

p = new UPIPayment();
p.pay(800);
}
}

class CreditCardPayment extends payment {
void pay(double amount) {
System.out.println("Paid "+amount +" using credit Card");
}
}

class UPIPayment extends payment {
void pay(double amount) {
System.out.println("Paid " + amount + " using UPI");
}
}
