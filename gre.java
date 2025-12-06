import java.util.*;
import java.lang.*;
public class gre
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter First Number:");
int f=obj.nextInt();

System.out.println("Enter Second Number:");
int s=obj.nextInt();
if(f>s)
{
System.out.println("First is Bigger");
}
else
{
System.out.println("Second is Bigger");
}
}
}