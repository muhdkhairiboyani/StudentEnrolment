package com.generation.service;

import com.generation.model.Course;
import com.generation.model.Student;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentService {
    private final Map<String, Student> students = new HashMap<>();

    // TODO - generate dummy students
    public StudentService() {
        // is there a method that allows to add a student to students HashMap
        subscribeStudent(new Student("001", "John Doe", "johndoe@gmail.com", new Date("01/01/2000")));
        subscribeStudent(new Student("002", "May Fair", "mayfair@gmail.com", new Date("02/02/2005")));
        subscribeStudent(new Student("003", "Steve Smith", "stevesmith@gmail.com", new Date("03/03/2010")));

    }

    public void subscribeStudent(Student student) {
        students.put(student.getId(), student);
    }

    public Student findStudent(String studentId) {
        if (students.containsKey(studentId)) {
            return students.get(studentId);
        }
        return null;
    }

    public boolean isSubscribed(String studentId) {
        //TODO implement this method
        // What do we need to perform here?
        // Ans: Check whether student is subscribed on this platform

        //return findStudent(studentId) != null; //simplify into one line

        Student student = findStudent(studentId);

        if (student != null)
            return true;

        return false;
    }

    public void showSummary() {
        //TODO implement
        //Show the student details and the enrolled courses

        System.out.println("Enrolled Students");

        for (String key : students.keySet()) {
            // first outer for loop prints out the student's info
            Student student = students.get(key);
            System.out.println(student);

            // an inner for loop to print out courses enrolled by the student
            List<Course> enrolledCourses = student.getApprovedCourses();


            if (enrolledCourses.size() > 0) {
                System.out.println("\tEnrolled Courses");

                for (Course course : enrolledCourses) {
                    System.out.println("\t" + course);
                }
            } else {
                System.out.println("\tNo course found.");
            }


        }

    }

    public void enrollToCourse(String studentId, Course course) {
        if (students.containsKey(studentId)) {
            students.get(studentId).enrollToCourse(course);
        }
    }

    // TODO - gradeStudent

    public void gradeStudent(String studentId, Course course) {

        // find the student by the id
        Student student = students.get(studentId);

        // pass the course credit to the student to add on
        student.setGrade(course.getCredits());

        System.out.println("Total grade of student: " + studentId + " is: " + student.getGrade());

    }

}
