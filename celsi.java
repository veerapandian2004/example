//task 33
import java.util.*;
public class celsi
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter the degree of kelvin :");
int kelvin=obj.nextInt();
int celsius=kelvin-273;
System.out.println("Kelvin to Celsius: "+celsius);
}
}