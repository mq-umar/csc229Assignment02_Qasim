package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author MoaathAlrajab
 */
public class DriverClass {
	
	public static void main(String[] args) {
		// ToDo 5: Fix the error

		// ToDo 6: Fix the constructor of Student class
		
		// ToDo 7: Add a toString method for Student class

        //new object
		Student std1= new Student("James", 20);
		
		// ToDo 8: Set the gpa of the student using the scanner and user
		// 			input and then print the output.

        //obtain input from user
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Enter GPA for " + std1.getName() + ": ");

        //ask for gpa
        while (!input.hasNextDouble()) {
            System.out.print("Please enter a number: ");
            input.next();
        }

        std1.setGpa(input.nextDouble());

        System.out.println(std1.displayStudent());
		
		// ToDo 9: add comments and explain your code
		
		// ToDo 10: submit using a pull request.
	}

}