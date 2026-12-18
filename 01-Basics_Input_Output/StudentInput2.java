import java.util.Scanner;

class program28
{
    public static void main(String A[])
    {
        Scanner scanner = null;
        String sName = null;
        int iAge = 0;
        float fMarks = 0.0f;

        scanner = new Scanner(System.in);

        System.out.println("Enter your name :");
         sName = scanner.next();         //exception

        System.out.println("Enter your age :");
        iAge = scanner.nextInt();

        System.out.println("Enter yout marks :");
        fMarks = scanner.nextFloat();
        
        System.out.println("Welcome "+sName);
        System.out.println("your age is :"+iAge);
        System.out.println("your marks is :"+fMarks);

    }
}