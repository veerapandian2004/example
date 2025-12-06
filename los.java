//task 21
import java.util.*;
public class los
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("enter the costprice");
int costprice=obj.nextInt();
System.out.println("enter the sellingprice");
int sellingprice=obj.nextInt();
int loss=costprice-sellingprice;
System.out.println("loss of cost: "+loss);
}
}