import java.util.Scanner;

import javax.security.auth.SubjectDomainCombiner;

class Digit
{   
    public void DisplayDigits(int iNo)
    {
        
        int iDigit = 0;

        while(iNo != 0)
        {

        iDigit = iNo % 10;
        iNo = iNo /10;                          
        System.out.println(iDigit);
        }
    }
}
class program124
{
    public static void main(String A[])
    {

    Scanner scanner = new Scanner(System.in);
    Digit digit  = new Digit();

    System.out.println("Enter Number");
    int iValue = scanner.nextInt();
    digit.DisplayDigits(iValue);

    }
}