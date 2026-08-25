// Student Marks Management Programimport java util.Scanner;
public class StudentMarks
{
  public static void main(String args[])
  {
     Scanner sc=new Scanner(System.in);

     String name=sc.nextLine();
     System.out.println("Enter Student Name");

     int s1marks=sc.nextInt();
     System.out.println("Enter Subject1 Marks);

     int s2marks=sc.nextInt();
     System.out.println("Enter Subject2 Marks);
     
     int s3marks=sc.nextInt();
     System.out.println("Enter Subject3 Marks);

     int s4marks=sc.nextInt();
     System.out.println("Enter Subject4 Marks);


     int s5marks=sc.nextInt();
     System.out.println("Enter Subject5 Marks);
     
     int total=s1+s2+s3+s4+s5;
     double percentage=double(total)/5

       System.out.println("\n--- Student Result ---");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);

     
    if(s1>=35 && s2>=35 && s3>=35 && s4>=35 && s5>=35)
    {
      System.out.println("Result:Pass");
     }
     else
     {
        System.out.println("Result:Fail");
     }
  }
}
   



     



     
     

