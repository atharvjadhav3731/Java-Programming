/*
 * File Name   : ArrayElementsSummation.java
 * Description : Reads a dynamic integer array and computes the sum of its elements via a static helper.
 * Input       : Array size and n integers
 * Output      : Array elements and their summation
 * Algorithm   : Linear accumulation
 * Time        : O(n)
 * Space       : O(n)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program345.java
 */

import java.util.Scanner;

class ArrayElementsSummation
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

    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0, iRet = 0;
        int ptr[] = null;
        Scanner scanner = null;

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
        
        // Step 3 : Deallocate the memory
        scanner = null;
        ptr = null;

        System.gc();
    }
}
