//task 31
import java.util.*;
public class force
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter mass: ");
int mass=obj.nextInt();
System.out.println("enter acceleration: ");
int acceleration=obj.nextInt();
int force=mass*acceleration;
System.out.println("force: "+force);
}
}