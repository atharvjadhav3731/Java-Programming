/*
 * File Name   : FixedSizeArrayInputDisplay.java
 * Description : Allocates a 5-element integer array with new int[5], reads values, and prints them.
 * Input       : 5 integers
 * Output      : Entered array elements
 * Algorithm   : Sequential array input and display
 * Time        : O(n)
 * Space       : O(n)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program342.java
 */

import java.util.Scanner;

class FixedSizeArrayInputDisplay
{
    public static void main(String A[])
    {
        // int Arr[5] = {0};   // Not allowed
        int Arr[] = new int[5];

        int iCnt = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the elements : ");
        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            Arr[iCnt] = scanner.nextInt();
        }

        System.out.println("Elements of the array are : ");
        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }
    }
}
