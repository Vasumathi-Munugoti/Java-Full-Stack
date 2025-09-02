class matrimony
{
public static void main(String [] args)
{
String gender="Male";
int age=25;
if(gender=="Male")
{
System.out.println("Gender is Male");
  if(age>=21)
  {
    System.out.println("you can get married");
  }
  else
  {
    System.out.println("be patience");
  }
}
else if(gender=="Female")
{
System.out.println("Gender is Female");
   if(age>=18)
   {
       System.out.println("You can get married");
   }
   else
   {
      System.out.println("Be patience");
   }
}
else
{
System.out.println("Invaild Gender");
}
}
}