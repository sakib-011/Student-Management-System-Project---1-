package classes;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Courses {

    static Scanner sc = new Scanner(System.in);
    private static final Map<String , String> courses = new HashMap<>();
    private static final Map<String , Integer> coursesCredit = new HashMap<>();


    Courses(){
        loadAllCourses();
    }


    public void loadAllCourses(){

        try{

            //Try to read file and load into courses :
            FileReader read = new FileReader("files/courses.txt");
            Scanner line = new Scanner(read);

            while(line.hasNextLine()){
                String newLine = line.nextLine();
                String[] courseCodeCourseTitle = newLine.split("::");
                if(courseCodeCourseTitle.length == 3){
                    courses.put(courseCodeCourseTitle[0].toLowerCase() , courseCodeCourseTitle[1].toLowerCase());
                    coursesCredit.put(courseCodeCourseTitle[0].toLowerCase() , Integer.parseInt(courseCodeCourseTitle[2]));
                }
            }
            read.close();
        }catch (IOException e){
            e.printStackTrace();
            System.err.println("Course file Not found.");
        }

    }






    public static void addNewCourse(){

            System.out.println("\n------ Add New Course -----");
            System.out.print("Enter the course code : ");
        String courseCode = sc.nextLine();
            System.out.print("Enter the course Title : ");
        String courseTitle = sc.nextLine();
        int credit =0;
        try{
            System.out.print("Enter the course credit : ");
            credit = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e){
            System.err.println("Invalid input try again.");
            e.printStackTrace();
            sc.nextLine();

        }

            if(courseCode.trim().isEmpty() || courseTitle.trim().isEmpty()){
                System.out.println("Invalid Input!");
                return;
            }
            if(courses.containsKey(courseCode)){
                System.out.println("This Course Already Available!.");
                return;
            }

            // Write in courses file : try to add new course into file :
        try{
            FileWriter addCourse = new FileWriter("files/courses.txt", true);
            addCourse.write(courseCode.toLowerCase() + "::" + courseTitle.toLowerCase() + "::" + credit + "\n");
            courses.put(courseCode, courseTitle);
            System.out.println("New Courses Added Successfully.");
            addCourse.close();
        } catch (IOException e) {
           e.printStackTrace();
            System.err.println("Course file Writing failed.");
        }

    }


    public static void viewAllCourses(){

        try{
            FileReader read = new FileReader("files/courses.txt");
            Scanner line = new Scanner(read);

            System.out.println("\n---- Courses Details -----");
            int i=0;
            while(line.hasNextLine()){
                String newline = line.nextLine();
                String[] courseCodeCourseTitle = newline.split("::");

                if(courseCodeCourseTitle.length == 3){
                    System.out.print("[ "+ (i+1) + " ] : Course Code  : " + courseCodeCourseTitle[0].toUpperCase() + " ----  ");
                    System.out.print("Course Title : " + AssignCourse.capitalizeWord(courseCodeCourseTitle[1]));
                    System.out.println(" ---- Credit : " + courseCodeCourseTitle[2]);
                }
                i++;
            }

            if(i==0){
                System.out.println("No Course available Here!!. First add Course.");
            }

            read.close();
        }catch (IOException e){
           e.printStackTrace();
            System.err.println("Course File Not Found.");
        }


    }


    public static boolean isAvailableCourseCode(String courseCode){

      return courses.containsKey(courseCode.toLowerCase());


    }

    public static boolean isAvailableCourseTitle(String courseTitle){

        return courses.containsValue(courseTitle.toLowerCase());

    }


    public static String getCourseTitle(String courseCode){
       return courses.get(courseCode.toLowerCase());
    }

    public static String getCourseCode(String courseTitle){

        for(String code : courses.keySet()){
            if (courses.get(code).equalsIgnoreCase(courseTitle.toLowerCase())) {
                return code;
            }
        }

        return "";
    }


    public  static void searchCourseByCourseCode(String courseCode){
        System.out.println("\n ---- Course Info ------");
        if(courses.containsKey(courseCode.toLowerCase())){
            System.out.println("\n[ * ] Course Code : " + courseCode.toUpperCase() + " ---- Course Title : " + AssignCourse.capitalizeWord(courses.get(courseCode.toLowerCase())) +
                    " ---- Credit : " + coursesCredit.get(courseCode.toLowerCase()));
        } else {
            System.out.println("\nCourse NOT FOUND !\n");
        }

    }

    public static int getCourseCredit(String courseCode){
        if(coursesCredit.containsKey(courseCode.toLowerCase())){
            return coursesCredit.get(courseCode);
        } else {
            return -1;
        }
    }




}
