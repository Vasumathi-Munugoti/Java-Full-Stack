class nestedif
{
public static void main(String[]args)
{
int a=10; 
if(a<=10)
{
System.out.println(a+" is lesser than equal to 10");

  if(a==5)
{
System.out.println(a+" is equal to 5");
}
  else
{
System.out.println(a+" is not equal to 5");
}
}
else
{
System.out.println(a+" is greater than equal to 10");
}
}
}