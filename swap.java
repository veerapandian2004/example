import java.util.*;
class swap
{
public static void main(String v[])
{
int a=20;
int b=30;

System.out.println("Before swape: ");
System.out.println("+++++++++++++++");
System.out.println("a= "+a);
System.out.println("b= "+b);

a=a+b;//a=20+30=50>a=50
b=a-b;//b=50-30=20>b=20
a=a-b;//a=50-20>a=30
System.out.println("After swape: ");
System.out.println("a= "+a);
System.out.println("b= "+b);
}
}
