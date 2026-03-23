  import  java.util.*;
class sum
{
         public static void main(String args[])
         {
		int m,n,x,y,sum=0;
		Scanner sc=new Scanner(System .in);
		System.out.println("enter the first number");
		x=sc.nextInt();
		System.out.println("enter second number");
		y=sc.nextInt();
		      while(x>0&&y>0)
                       {
				m=x%10;
				n=y%10;
				sum=sum+m*n;
				x=x/10;
				y=y/10;
		       }
            	if(x!=y)
		System.out.println("number must have same number of digits");
		else
		System.out.println("sum of product of corresponding digits="+sum);
	}
}