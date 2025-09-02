class loginvalidation
{
public static void main(String [] args)
{
String username="chitty";
int password=66;
if(username=="chitty")
{
System.out.println("Username is valid");
   if(password==66)
{
System.out.println("Password is valid");
System.out.println("Login is successful");
}
else
{
System.out.println("Password is invalid");
}
}
else
{
System.out.println("Username is invalid");
System.out.println("Login is unsuccessful");
}
}
}