import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the number of subject : " );
        int subjects =obj.nextInt();

        int totalMarks =0;
        char grade;

        for(int i=1; i<=subjects; i++){
            System.out.print("Enter the  marks "+ i +" (out of 100) : ");
            int marks=obj.nextInt();

            while (marks <0 || marks>100) {
                System.out.println("its marks is in valid please enter the correct marks!");
                marks =obj.nextInt();         
            }

            totalMarks += marks;
        }

        double averagePercentage = (double)totalMarks / subjects;
        

        if (averagePercentage>=100) {
            grade ='O';
        }
        else if (averagePercentage>=80 ) {
            grade ='A';    
        }
        else if (averagePercentage>=70) {
            grade ='B';
        }
        else if (averagePercentage>=60) {
            grade ='C';
        }
        else if (averagePercentage>=50) {
            grade ='D';
        }
        else{
            grade ='F';
        }
        System.out.println();
        System.out.println("-----Student Result-----");
        System.out.println("Total Marks = "+ totalMarks +" / "+ (subjects *100));
        System.out.printf("Average Percentage = %.2f%%\n ",averagePercentage);
        System.out.println("Grade = " + grade);

        obj.close();

    }
}