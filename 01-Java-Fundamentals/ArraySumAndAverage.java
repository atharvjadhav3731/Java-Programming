/*
 * File Name   : ArraySumAndAverage.java
 * Description : Reads a dynamic integer array and computes both summation and floating-point average.
 * Input       : Array size and n integers
 * Output      : Array elements, summation, and average
 * Algorithm   : Linear accumulation with float cast
 * Time        : O(n)
 * Space       : O(n)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program346.java
 */

import java.util.Scanner;

class ArraySumAndAverage
{
    public static int Summation(int Arr[])
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }

        return iSum;
    }

    public static float Average(int Arr[])
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }

        return ((float)iSum / (float)Arr.length);
    }

    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0, iRet = 0;
        int ptr[] = null;
        Scanner scanner = null;
        float fRet = 0.0f;

        scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements : ");
        iSize = scanner.nextInt();

        // Step 1 : Allocate the memory
        ptr = new int[iSize];

        // Step 2 : Use the memory
        System.out.println("Enter the elements : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        System.out.println("Elements of the array are : ");
        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            System.out.println(ptr[iCnt]);
        }

        iRet = Summation(ptr);
        System.out.println("Addition is : "+iRet);
        
        fRet = Average(ptr);
        System.out.println("Average is : "+fRet);
        
        // Step 3 : Deallocate the memory
        scanner = null;
        ptr = null;

        System.gc();
    }
}
