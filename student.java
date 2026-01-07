class student{
String name;
int rollnum;
int marks;

void setDetails(String n,int r,int m){
name=n;
rollnum=r;
marks=m;
}

void displayDetails(){
System.out.println("Name:"+name);
System.out.println("Roll Number:"+rollnum);
System.out.println("Marks:"+marks);
}

boolean isPassed(){
if (marks>=40)
return true;
else
return false;
}

public static void main(String[] args){
student s1=new student();
s1.setDetails("Ravi",101,75);
s1.displayDetails();
System.out.println("Passed:"+s1.isPassed());

student s2=new student();
s2.setDetails("Anu",102,32);
s2.displayDetails();
System.out.println("Passed:"+s2.isPassed());
}
}