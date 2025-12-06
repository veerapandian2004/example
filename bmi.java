//task 22
import java.util.*;
public class bmi
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("enter weight");
int weight=obj.nextInt();
System.out.println("enter height");
int height=obj.nextInt();
double bmi=weight/(height*height);
System.out.println("Body MAss Index:"+bmi);
}
}