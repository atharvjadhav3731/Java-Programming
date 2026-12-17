/*
 * File Name   : EvenOddCheck.java
 * Description : Checks whether an input integer is even or odd using if-else selection.
 * Input       : One integer
 * Output      : Number is even / number is odd
 * Algorithm   : Modulo division check (no % 2 == 0)
 * Time        : O(1)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Renamed from Selection1.java
 */

import java.util.*;
class EvenOddCheck {
    
    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);
        int no =0;
        System.out.print("Enter Number : ");
        no = sobj.nextInt();
        if(no % 2 == 0){
            System.out.println("Number is even");
        }else{
            System.out.println("number is odd");
        }
    }
}
