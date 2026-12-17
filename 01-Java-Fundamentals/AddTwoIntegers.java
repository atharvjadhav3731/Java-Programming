/*
 * File Name   : AddTwoIntegers.java
 * Description : Reads two integers from the user using Scanner and prints their sum.
 * Input       : Two integers
 * Output      : Addition is :<Ans>
 * Algorithm   : Arithmetic addition
 * Time        : O(1)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Renamed from Addition.java
 */

import java.util.Scanner;
class AddTwoIntegers
{
    public static void main(String A[])
    {
        int no1=0, no2=0, Ans=0 ;
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter First Number :");
        no1 = sobj.nextInt();

        System.out.println("Enter Second Number :");
        no2 = sobj.nextInt();

        Ans = no1 + no2;

        System.out.println("Addition is :"+Ans);

    }

}
