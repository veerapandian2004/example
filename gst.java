//task 35
import java.util.*;
public class gst
{
public static void main(String v[])
{
Scanner obj=new Scanner(System.in);
System.out.println("Enter price: ");
int price=obj.nextInt();
System.out.println("Enter gstpercent: ");
int gstpercent=obj.nextInt();
int gstamount=(price*gstpercent)/100;
System.out.println("GSTAMOUNT :"+gstamount);
}
}