         import  java.util.*;
      class  student
{       
     public static  void main(String args[])
       {
           String name,grd;
            int m1,m2,m3;
            double total,avg;
            Scanner sc=new Scanner(System .in);
            System.out.println("enter student name");
            name=sc.nextLine();
            System.out.println("enter marks for 1st subject");
            m1=sc.nextInt();
            System.out.println("enter the marks for 2nd subject");
            m2=sc.nextInt();
           System.out.println("enter the marks for 3rd subject");
           m3=sc.nextInt();
           total=m1+m2+m3;
           avg=total/3;
                   if(m1<35||m2<35||m3<35)
                      {
                          grd="fail";
                      }
                      else
                      {
                                  if(avg>85)
                                        grd="d";
                      else if(avg>60)
                                        grd="first class";
                       else if(avg>50)
                                        grd="second class";
                     else 
                                       grd="pass";
                     }
             System.out.println("student name="+name);
             System.out.println("student mark1="+m1);
             System.out.println("student mark2="+m2);
             System.out.println("student mark3="+m3);
             System.out.println("student total marks="+total);
             System.out.println("student average="+avg);
             System.out.println("student grade="+grd);
		sc.close();
	}
}

