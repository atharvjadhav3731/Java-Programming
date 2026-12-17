/*
 * File Name   : ArrayTraversalUsingLength.java
 * Description : Traverses an integer array dynamically using Arr.length as the loop bound.
 * Input       : None
 * Output      : 10 20 30 40 50 (one per line)
 * Algorithm   : Linear array traversal
 * Time        : O(n)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program340.java
 */

class ArrayTraversalUsingLength
{
    public static void main(String A[])
    {
        int Arr[] = {10,20,30,40,50};
        int iCnt = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }
    }
}
