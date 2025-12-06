import java.util.*;
public class prof
{
public static void main(String[] v)
{
Scanner obj=new Scanner(System.in);
System.out.println("enter Sellingprice: ");
int sellingprice=obj.nextInt();
System.out.println("enter costprice: ");
int costprice=obj.nextInt();
int profit=sellingprice-costprice;
System.out.println("profit: "+profit);
}
}