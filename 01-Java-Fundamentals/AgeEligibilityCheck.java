/*
 * File Name   : AgeEligibilityCheck.java
 * Description : Checks age eligibility (>= 18) using an if-else conditional statement.
 * Input       : Integer age
 * Output      : Eligible / Not Eligible
 * Algorithm   : Threshold comparison
 * Time        : O(1)
 * Space       : O(1)
 * Author      : Atharav Jadhav (@atharvjadhav3731)
 * Note        : Renamed from Selection2.java
 */

import java.util.*;
class AgeEligibilityCheck {
    
    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);
        int Age =0;
        System.out.print("Enter Your Age : ");
        Age = sobj.nextInt();
        if(Age >= 18){
            System.out.println("Eligible");
        }else{
            System.out.println("Not Eligible");
        }
    }
}
