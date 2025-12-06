//task 34
import java.util.*;
public class ti
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter distance");
int distance=obj.nextInt();
System.out.println("enter the speed");
int speed=obj.nextInt();
int time=distance/speed;
System.out.println("TimeofSpend :"+time);
}
}