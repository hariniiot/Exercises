class Employee {
static String companyname;
static int employeeCount = 0;

int employeeId;
String employeeName;

Employee(String name) {
employeeName = name;
employeeCount = employeeCount + 1;
employeeId = employeeCount;
}

static int getEmployeeCount() {
return employeeCount;
}

void displayEmployee() {
System.out.println("ID: " + employeeId);
System.out.println("Name: " + employeeName);
System.out.println("Company: " + companyname);
}
}

class EmployeeMain {
public static void main(String[] args) {
Employee.companyname = "TechCorp";

Employee e1 = new Employee("Ravi");
Employee e2 = new Employee("Meena");

e1.displayEmployee();
e2.displayEmployee();

System.out.println("Total Employees: " + Employee.getEmployeeCount());
}
}
