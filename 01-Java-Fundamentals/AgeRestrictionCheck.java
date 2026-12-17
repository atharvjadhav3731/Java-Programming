/*
 * File Name   : AgeRestrictionCheck.java
 * Description : Checks age restriction (< 18) using an inverted if-else condition.
 * Input       : Integer age
 * Output      : Not Eligible / Eligible
 * Algorithm   : Threshold comparison
 * Time        : O(1)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Renamed from Selection3.java
 */

import java.util.*;
class AgeRestrictionCheck {
    
    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);
        int Age =0;
        System.out.print("Enter Your Age : ");
        Age = sobj.nextInt();
        if(Age < 18){
            System.out.println("Not Eligible");
        }else{
            System.out.println("Eligible");
        }
    }
}
