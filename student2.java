class student2

{
public String name;
private int marks;
protected String grade;
int rollno;

void setMarks(int m)
{
if(m>=0 && m<=100)
{
marks=m;
calculateGrade();
}
}

private void calculateGrade()
{
if(marks>=40)
grade="Pass";
else
grade="Fail";
}

String getGrade()
{
return grade;
}
}