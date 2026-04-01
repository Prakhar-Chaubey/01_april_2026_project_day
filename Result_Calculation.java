//Create a program that takes marks of 5 subjects , stores them in a 1D array , calculates total and average marks , assigns a grade and display the result.

import java.util.*;
public class Result_Calculation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int marks[];
        int sum = 0;

        marks = new int[5];
        System.out.println("Enter your 5 subjects number :");
        for(int i=0;i<5;i++){
            marks[i]=sc.nextInt();
        }
        for(int j=0;j<5;j++){
        sum=sum+marks[j];
        }

        System.out.println("Total Marks : "+sum);
        float average=sum/5;
        System.out.println("Average Marks : "+average);
        if(average>=90){
            System.out.println("Grade : A");
            System.out.println("Result : Pass");
        }
        else if(average>=75){
            System.out.println("Grade : B");
            System.out.println("Result : Pass");
        }else if(average>=60){
            System.out.println("Grade : C");
            System.out.println("Result : Pass");
        }else if(average>=40){
            System.out.println("Grade : D");
            System.out.println("Result : Pass");
        }
        else
            System.out.println("Result : Fail");
        
        int max=0;
        int min=0;

        for(int i=0;i<5;i++){
            if(marks[i]>75){
                max++;
            }
            else if(marks[i]<40)
                min++; 
        }
        System.out.println("Your subject marks above 75 is "+max+" and below is "+min+"");

    }
}
