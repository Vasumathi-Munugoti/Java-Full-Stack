class switchcase
{
public static void main(String [] args)
{
char grade='C';
switch(grade)
{
 case 'A':
  System.out.println("Excellent performance");
  break;
 case 'B':
  System.out.println("Good performance");
  break;
 case 'C':
  System.out.println("Bad performance :(");
  break;
 default:
  System.out.println("Invalid Grade");
}
}
}