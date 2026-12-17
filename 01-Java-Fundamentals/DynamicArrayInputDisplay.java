/*
 * File Name   : DynamicArrayInputDisplay.java
 * Description : Allocates a runtime-sized integer array, reads elements, and displays them.
 * Input       : Array size and n integers
 * Output      : Entered array elements
 * Algorithm   : Dynamic array allocation and traversal
 * Time        : O(n)
 * Space       : O(n)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program343.java
 */

import java.util.Scanner;

class DynamicArrayInputDisplay
{
    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0;
        int ptr[] = null;   // int *ptr = NULL;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements : ");
        iSize = scanner.nextInt();

        // ptr = (int *)malloc(sizeof(int) * iSize);  -> C
        // ptr = new int[iSize];    -> C++
        // Step 1 : Allocate the memory
        ptr = new int[iSize];   // -> Java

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

        // Step 3 : Deallocate the memory
    }
}
