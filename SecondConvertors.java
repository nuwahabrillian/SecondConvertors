

package vu.secondconvertors;

import java.util.Scanner;

public class SecondConvertors {

    public static void main(String[] args) {
        //create a scanner object to get user input
        Scanner input=new Scanner(System.in);
        
        System.out.print("Enter the total number of seonds:");
        int totalseconds=input.nextInt();
        
        //calculate minutes and remaining seconds
        int minutes=totalseconds/60;
        int remainingseconds=totalseconds%60;
        
        //Display the results
        System .out.println(totalseconds+"seconds is equal to"+minutes+"minute(s) and"+remainingseconds+"second(s).");
        
        //close the Scanner
        input.close();
        
    }
}
