/*
 * File Name   : ArrayDeclarationSyntaxError.java
 * Description : Demonstrates that C/C++-style fixed array size syntax (int Arr[5]) is illegal in Java.
 * Input       : None
 * Output      : Compile-time syntax error (intentional educational example)
 * Algorithm   : Invalid Java array declaration check
 * Time        : O(1)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program341.java; intentional negative example
 */

import java.util.Scanner;

class ArrayDeclarationSyntaxError
{
    public static void main(String A[])
    {
        int Arr[5] = {0};   // Not allowed
        int iCnt = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the elements : ");
        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }
    }
}
