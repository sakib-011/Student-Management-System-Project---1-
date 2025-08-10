package classes;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AssignCourse {

    static Scanner sc = new Scanner(System.in);
    static Courses courses = new Courses();


    // Assign courses to Student using their Student ID.
    public static void assignCourses(int id) {
        int totalCredit = findCredit(id);
        try{
            int choice = 0;
            FileWriter assignCourse = new FileWriter("files/assignCourses.txt", true);
            while(true){

                if(totalCredit == 14){
                    System.out.println("This Student taken Already 14 Credit.");
                    return;
                } else if (totalCredit < 14) {
                    System.out.println("\nSearch Course by Course Code or Course Title : ");
                    System.out.println("1. Course Code");
                    System.out.println("2. Course Title");
                    System.out.println("3. Exit");
                    System.out.print("Enter your choice : ");
                    try {
                        choice = sc.nextInt();
                        sc.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("\nInvalid input! Try again.\n");
                        sc.nextLine();
                    }

                    if (choice == 1) {
                        System.out.print("Enter the course code : ");
                        String courseCode = sc.nextLine();
                        if (Courses.isAvailableCourseCode(courseCode.toLowerCase())) {
                            if (isCourseAlreadyTaken(id, courseCode.toLowerCase())) {
                                System.out.println("Student id : [ " + id + " ] This Student already taken this course.");
                                break;
                            }
                            int credit = Courses.getCourseCredit(courseCode.toLowerCase());

                            if(totalCredit+credit <= 14){
                                assignCourse.write(id + "," + courseCode.toLowerCase() + "," + Courses.getCourseTitle(courseCode.toLowerCase())+ "," + credit + "\n");
                                totalCredit += credit;
                                System.out.println("Add Course Successfully.");
                                assignCourse.close();
                                break;
                            } else {
                                System.out.println("Maximum 14 Credit Allow");
                                System.out.println("This student already " + totalCredit + " credit taken.");
                                break;
                            }

                        } else {
                            System.out.println("This Course not Available.!!");
                        }


                    } else if (choice == 2) {
                        System.out.println("Enter the course Title : ");
                        String courseTitle = sc.nextLine();

                        if (Courses.isAvailableCourseTitle(courseTitle.toLowerCase())) {

                            if (isCourseAlreadyTaken(id, courseTitle)) {
                                System.out.println("Student id : [ " + id + " ] This Student already taken this course.");
                                break;
                            }
                            int credit = Courses.getCourseCredit(Courses.getCourseCode(courseTitle.toLowerCase()));

                            if(totalCredit+credit <= 14){
                                assignCourse.write(id + "," + Courses.getCourseCode(courseTitle.toLowerCase()) + "," + courseTitle.toLowerCase() + "," + credit + "\n");
                                totalCredit += credit;
                                System.out.println("Add Course Successfully.");
                                assignCourse.close();
                                break;
                            } else {
                                System.out.println("Maximum 14 Credit Allow");
                                System.out.println("This student already " + totalCredit + " credit taken.");
                                break;
                            }


                        } else {
                            System.out.println("This Course not Available.!!");

                        }


                    } else if (choice == 3) {
                        System.out.println("Thank you.");
                        assignCourse.close();
                        break;
                    } else if (choice < 0 || choice > 3) {
                        System.out.println("Wrong Choice Try again.");
                    }

                }


                if (choice == 3) {
                    assignCourse.close();
                    return;
                }
            }
            assignCourse.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("\n -- Add More Course --");
        System.out.println("1. YES");
        System.out.println("2. NO");
        System.out.print("Enter your choice :");
        int newChoice = 0;
        try{
            newChoice = sc.nextInt();
        }catch (InputMismatchException e){
            System.out.println("Invalid input!!");
            sc.nextLine();
        }

        if(newChoice == 1){
            assignCourses(id);
        } else {
            return;
        }


    }



    // View does Student get their classes.Courses or not.
    public static void viewStudentCourses() {

        System.out.println("\n---- View Student Courses ----");
        int id = 0;
        try {
            System.out.print("Enter Student Id : ");
            id = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Try again.");
            sc.nextLine();
            return;
        }

        String studentId = String.valueOf(id);
        boolean flag = true;
        try {
            FileReader assignCourses = new FileReader("files/assignCourses.txt");
            Scanner line = new Scanner(assignCourses);

            System.out.println("Student ID : " + id);
            int totalCredit = findCredit(id);
            System.out.println("\nCourses List : --->");
            int i=0;
            while (line.hasNextLine()) {
                String newLine = line.nextLine();
                String[] info = newLine.split(",");

                if (info[0].equals(studentId)) {
                    flag = false;
                        System.out.println("[ " + (i+1) + " ]  : " + " Credit :  " + info[3] + " ---- Course Code : " + info[1].toUpperCase() + " ---- Course Title : " + capitalizeWord(info[2]));
                        i++;
                }
            }
            System.out.println("Total Credit : " + totalCredit);

            if (flag) {

                if(!Student.isStudentIDValid(id)){
                    System.out.println("Student Id not found! Check Student Id valid or not.");
                } else {
                    System.out.println("This student doesn't take any course.");
                }



            }
            assignCourses.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static boolean isCourseAlreadyTaken(int id , String course){

        try{
            FileReader read = new FileReader("files/assignCourses.txt");
            Scanner line = new Scanner(read);

            while(line.hasNextLine()){
                String newLine = line.nextLine();
                String[] info = newLine.split(",");

                if(info[0].equals(String.valueOf(id))){
                    if(info[1].equals(course)){
                        read.close();
                        return true;
                    }
                    if(info[2].equals(course)){
                        read.close();
                        return true;
                    }
                }
            }

            read.close();
            return false;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static String capitalizeWord(String str){
        String[] newStr = str.split(" ");
        StringBuilder result = new StringBuilder();
            for(String word : newStr){
                 result.append(word.substring(0, 1).toUpperCase());
                         result.append(word.substring(1));
                                 result.append(" ");

        }

        return result.toString();
    }

    public static int findCredit(int studentId){
        int totalCredit = 0;
        try{
            FileReader file = new FileReader("files/assignCourses.txt");
            Scanner line = new Scanner(file);

            while(line.hasNextLine()){
                String newLine = line.nextLine();

                if (newLine.isEmpty()) {
                    continue;
                }

                String[] info = newLine.split(",");

                if(Integer.parseInt(info[0]) == studentId){
                    totalCredit += Integer.parseInt(info[3]);
                }
            }
            file.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.println("Assign Courses file not found.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Assign Courses file read failed.");
        }

        return totalCredit;
    }

}
