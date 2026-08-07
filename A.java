import java.util.Scanner;
public class A
{
Scanner sc=new Scanner(System.in);
void add()
{
System.out.print("enter your first num:");
int a=sc.nextInt();
System.out.print("enter your second num:");
int b=sc.nextInt();
int c=a+b;
System.out.println("sum of given two numbers:"+c);
}
}
class B extends A
{
void sub()
{
System.out.print("enter your first num:");
int a=sc.nextInt();
System.out.print("enter your second num:");
int b=sc.nextInt();
int c=a-b;
System.out.println("subtraction of given two numbers:"+c);
}
public static void main(String[] args)
{
B obj=new B();
obj.add();
obj.sub();
obj.sc.close();
}
}
