import java.util.Scanner;

class program342
{
    public static void main(String A[])
    {
        int arr[] = new int[5];

        int iCnt = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the no.of elements:");
        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            arr[iCnt] = scanner.nextInt();
        }
        
        System.out.println("elements of the array are :");
        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            System.out.println(arr[iCnt]);
        }
    }
}