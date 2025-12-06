//task 28
import java.util.*;
public class per
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("enter the obtainedmarks: ");
int obtainedmarks=obj.nextInt();
System.out.println("enter the totalmarks: ");
int totalmarks=obj.nextInt();
int percentage=(obtainedmarks*100)/totalmarks;
System.out.println("percentage: "+percentage);
}
}