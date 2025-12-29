package com.generation.utils;

import com.generation.model.Student;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PrinterHelper
{



    public static void showMainMenu(){


        System.out.println( "|-------------------------------|" );
        System.out.println( "| Welcome to StudentGen         |" );
        System.out.println( "|-------------------------------|" );
        System.out.println( "| Select 1 option:              |" );
        System.out.println( "| . 1 Register Student          |" );
        System.out.println( "| . 2 Find Student              |" );
        System.out.println( "| . 3 Grade Student             |" );
        System.out.println( "| . 4 Enroll Student to Course  |" );
        System.out.println( "| . 5 Show Students Summary     |" );
        System.out.println( "| . 6 Show Courses Summary      |" );
        System.out.println( "| . 7 Exit                      |" );
        System.out.println( "|-------------------------------|" );
    }

    public static Student createStudentMenu( Scanner scanner )
        throws ParseException
    {
        System.out.println( "|-------------------------------------|" );
        System.out.println( "| . 1 Register Student                |" );
        System.out.println( "|-------------------------------------|" );
        System.out.println( "| Enter student name:                 |" );
        String name = scanner.next();
        System.out.println( "| Enter student ID:                   |" );
        String id = scanner.next();
        System.out.println( "| Enter student email:                |" );
        String email = scanner.next();
        System.out.println( "| Enter student birth date(mm/dd/yyyy)|" );
        DateFormat formatter = new SimpleDateFormat( "MM/dd/yyyy");

        // DONE - validate date format and catch exception to avoid crash
        formatter.setLenient(false); // strict date validation

        Date birthDate = null;  // null because User has not entered a Valid date
        boolean dateValidated = false;

        // DONE - Check if brithDAte is a VALID birthDate
        // validate that birthDAte must not be in the future
        do {
            try {
                birthDate = formatter.parse(scanner.next());

                Date today = new Date();

                // Check if birthDate is in the future
                if (birthDate.after(today)) {
                    System.out.println("Birth date is in the future. Enter your correct birth date.");
                }
                // Prevent unrealistic ages (older than 120)
                else {
                    dateValidated = true;
                }

            } catch (ParseException e) {
                System.out.println("Invalid date format. Please enter date as MM/DD/YYYY");
            }
        } while (!dateValidated);

        System.out.println( "|-------------------------------------|" );
        Student student = new Student( id, name, email, birthDate );
        System.out.println( "Student Successfully Registered! " );
        System.out.println(student);
        return student;
    }

}
