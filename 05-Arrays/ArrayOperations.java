import java.util.Scanner;

class program345
{

    public static int summation(int arr[])
    {
        int iSum = 0;
        int iCnt = 0;

        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            iSum = iSum + arr[iCnt];
        }

        return iSum;
    }

    public static float avarage(int arr[])
    {
        int iSum = 0;
        int iCnt = 0;

        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            iSum = iSum + arr[iCnt];
        }

        return (float)iSum / (float)arr.length;
    }

    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0;
        int ptr[] = null;
        int iRet = 0;
        float fRet = 0;

        Scanner scanner = null;
        scanner = new Scanner(System.in);

        System.out.println("Enter the no.of elements :");
        iSize = scanner.nextInt();

        //step 1 : allocate the memory
        ptr = new int[iSize];

        //step 2 : use the memory
        System.out.println("Enter the no.of elements:");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }
        
        System.out.println("elements of the array are :");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            System.out.println(ptr[iCnt]);
        }

        iRet = summation(ptr);
        System.out.println("Addition is "+iRet);

        fRet = avarage(ptr);
        System.out.println("avarage is "+fRet);

        //step 3 : deallocate the memory
        scanner = null;
        ptr = null;

        System.gc();
    
    }

}