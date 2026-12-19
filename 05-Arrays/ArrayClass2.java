import java.util.Scanner;

class Number
{
    private int arr[];

    public Number(int iSize)
    {
        arr = new int[iSize];
    }

    public void Accept()
    {
        Scanner scanner = new Scanner(System.in);
        int iCnt = 0;

        System.out.println("Enter the elements :");

        for(iCnt = 0; iCnt < arr.length ;iCnt++)
        {
            arr[iCnt] = scanner.nextInt();
        }
    }

    public void Display()
    {
        int iCnt = 0;

        System.out.println("Elments of the array are :");
        for(iCnt = 0; iCnt < arr.length ;iCnt++)
        {
            System.out.println(arr[iCnt]);
        }
    }

    public int summation()
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < arr.length ;iCnt++)
        {
            iSum = iSum + arr[iCnt];
        }
        return iSum;
    }

    public float avarage()
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < arr.length ;iCnt++)
        {
            iSum = iSum + arr[iCnt];
        }
        return ((float)iSum / (float) arr.length);
    }

    

}

class program357
{
    public static void main(String A[])
    {
        int iRet = 0;
        float fRet = 0.0f;

        Number nobj1 = new Number(5);   
        nobj1.Accept();
        nobj1.Display();

        iRet = nobj1.summation();
        System.out.println("addition is :"+iRet);

        fRet = nobj1.avarage();
        System.out.println("avarage is :"+fRet);

        nobj1 = null;
        System.gc();
    }
}