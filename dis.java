//task 26
import java.util.*;
public class dis
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter the price: ");
int price=obj.nextInt();
System.out.println("Enter the discountpercent" );
int discountpercent=obj.nextInt();
int discount=(price*discountpercent)/100;
System.out.println("Discount of the product: "+discount);
}
}