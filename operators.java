class operators
{
public static void main(String[]args)
{

/*Arithematic operators*/
int a=10;
int b=5;
int sum=a+b;
System.out.println("Sum:"+sum);
System.out.println(a-5);
System.out.println(b*2);
System.out.println(a/5);
System.out.println(b%2);
System.out.println("----------------------------------------");

/*Assignment operators*/
int x=10;
System.out.println(x);
x+=5;
System.out.println(x);
x-=4;
System.out.println(x);
x*=2;
System.out.println(x);
x/=2;
System.out.println(x);
System.out.println("----------------------------------------");

//Relational/Comparsion operators
int p=10;
int q=20;
System.out.println(p<q);
System.out.println(p>q);
System.out.println(p<=q);
System.out.println(p>=q);
System.out.println(p==q);
System.out.println(p!=q);
System.out.println("--------------------------------------------");

//Logical operators
int j=1;
int k=2;
boolean r=j<k && j==1;
boolean v=j>k || j==1;

System.out.println(r);
System.out.println(v);
System.out.println(!r);
System.out.println("--------------------------------------------");

//Unary operator
int c=5;
c++;
System.out.println(c); //6
c--;
System.out.println(c); //5

int d=10;
int e=d++;
System.out.println(d+" "+e); //post increment=11 10

int f=10;
int g=++f;
System.out.println(f+" "+g); //pre increment=11 11

int h=10;
int i=h--;
System.out.println(h+" "+i); //post decrement=9 10

int l=10;
int m=--l;
System.out.println(m+" "+l); //pre decrement=9 9
System.out.println("--------------------------------------------");


//Ternary operator
int o=10;
int n=5;
int max=o<n ? o : n;
System.out.println(max);//5

}
}