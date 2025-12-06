//task 24
import java.util.*;
public class sal
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("enter the basic salary: ");
int basic=obj.nextInt();
System.out.println("enter the hra of salary: ");
int hra=obj.nextInt();
System.out.println("enter the da of the salary: ");
int da=obj.nextInt();
int totalsalary=basic+hra+da;
System.out.println("total Salary of the person : "+totalsalary);
}
}