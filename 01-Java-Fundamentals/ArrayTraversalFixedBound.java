/*
 * File Name   : ArrayTraversalFixedBound.java
 * Description : Traverses an initialized integer array using a fixed upper loop bound.
 * Input       : None
 * Output      : 10 20 30 40 50 (one per line)
 * Algorithm   : Linear array traversal
 * Time        : O(n)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Added from recovery/java/program339.java
 */

class ArrayTraversalFixedBound
{
    public static void main(String A[])
    {
        int Arr[] = {10,20,30,40,50};
        int iCnt = 0;

        for(iCnt = 0; iCnt < 5; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }
    }
}
