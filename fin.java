//task 27
import java.util.*;
public class fin
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter the price: ");
int price=obj.nextInt();
System.out.println("Enter the discount: ");
int discount=obj.nextInt();
int finalprice=price-discount;
System.out.println("Finalprice of the product: "+finalprice);
}
}