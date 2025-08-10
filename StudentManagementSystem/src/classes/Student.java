package classes;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Student {

    static Scanner sc = new Scanner(System.in);


    // Add new student with full details :
    public static void addStudent() {

        if(findLastStudentId() == -1){
            System.out.println("\nThis is the first Student add in this file.");
        } else {
            System.out.println("\nThe last student ID in this file is : " + findLastStudentId());
        }
        try {
            FileWriter student = new FileWriter("files/students.txt", true);
            System.out.println("\n---- Add new Student ----");

            try {


                int id = 0;
                int attempted = 3;
                while(true){
                    if(attempted == 0){
                        return;
                    }

                    System.out.print("Enter Student Id        : ");
                    id = sc.nextInt();
                    sc.nextLine();
                    if(isStudentIDValid(id)){
                        System.out.println("\nThis Student id already exists.");
                        attempted++;
                    } else if (!(id >= 0)) {
                        System.out.println("\nThis id is not valid.Try again.");
                    } else {
                        break;
                    }

                    attempted--;
                    if(attempted == 1){
                        System.out.println("Last attempted.\n");
                    } else {
                        System.out.println("Remain attempted : " + attempted + "\n");
                    }

                }



                String name = "";
                attempted = 3;
                while(true){
                    if(attempted == 0){
                        return;
                    }
                    System.out.print("Enter Student Name      : ");
                    name = sc.nextLine();
                    if (!isValidName(name)) {
                        System.out.println("\nInvalid Name! Try again");
                    } else {
                        break;
                    }

                    attempted--;
                    if(attempted == 1){
                        System.out.println("Last attempted.\n");
                    } else {
                        System.out.println("Remain attempted : " + attempted + "\n");
                    }
                }




                String program = "";
                attempted = 3;
                while(true){
                    if(attempted == 0){
                        return;
                    }
                    System.out.print("Enter Student Program   : ");
                    program = sc.nextLine();
                    if(!isValidName(program)){
                        System.out.println("\nInvalid Program! Try again.");
                    }else {
                        break;
                    }
                    attempted--;
                    if(attempted == 1){
                        System.out.println("Last attempted.\n");
                    } else {
                        System.out.println("Remain attempted : " + attempted + "\n");
                    }
                }


                int batch = -1;
                attempted = 3;
                while (true){
                    if(attempted == 0){
                        return;
                    }
                    System.out.print("Enter Student Batch     : ");
                    batch = sc.nextInt();
                    sc.nextLine();
                    if (batch <= 0) {
                        System.out.println("\nInvalid Batch! Try again.");
                    } else {
                        break;
                    }
                    attempted--;
                    if(attempted == 1){
                        System.out.println("Last attempted.\n");
                    } else {
                        System.out.println("Remain attempted : " + attempted + "\n");
                    }
                }



                System.out.print("Enter Student Password   : ");
                String password = sc.nextLine();

                double cgpa = -1;
                attempted = 3;
                while(true){
                    if(attempted == 0){
                        return;
                    }
                    System.out.print("Enter Student CGPA       : ");
                    cgpa = sc.nextDouble();
                    if (cgpa < 0 || cgpa > 4) {
                        System.out.println("\nInvalid CGPA! Try again.");
                    } else {
                        break;
                    }


                    attempted--;
                    if(attempted == 1){
                        System.out.println("Last attempted.\n");
                    } else {
                        System.out.println("Remain attempted : " + attempted + "\n");
                    }
                }



                student.write(id + "," + name + "," + program + "," + batch + "," + password + "," + cgpa + "\n");
                student.close();
                System.out.println("New Student add Successfully.");

            } catch (InputMismatchException e) {
                System.err.println("Invalid input! Please try again.");
                sc.nextLine();
            }
        } catch (IOException e) {
           e.printStackTrace();
            System.err.println("Student File Write Failed");
        }
    }



    // View all student in student.txt file.
    public static void viewAllStudent() {

        try {
            FileReader student = new FileReader("files/students.txt");
            Scanner line = new Scanner(student);
            System.out.println("\n---- All Student Info ----");
            int i = 1;
            while (line.hasNextLine()) {
                String newLine = line.nextLine();
                String[] info = newLine.split(",");

                if(info.length > 2){
                    System.out.println("[" + i + "] :   Student Id : " + info[0] +
                            "   Name : " + info[1] +
                            "   Program : " + info[2] +
                            "   Batch : " + info[3] +
                            "   CGPA : " + info[5]);
                    i++;
                }

            }
            student.close();
        } catch (IOException e) {
            System.err.println("Student file read failed.(viewAllStudent method)");
            e.printStackTrace();
        }
    }



    // Search student using Their Student ID .
    public static void searchStudent() {
        System.out.println("\n---- Search Student by their Student Id ----");
        int id = 0;
        try {
            System.out.print("Enter Student Id : ");
            id = sc.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("Invalid input! Try again.");
            sc.nextLine();
            return;
        }
        String searchId = String.valueOf(id);
        boolean flag = true;

        try {
            FileReader student = new FileReader("files/students.txt");
            Scanner line = new Scanner(student);
            while (line.hasNextLine()) {
                String newLine = line.nextLine();
                String[] info = newLine.split(",");
                if (info[0].equals(searchId)) {
                    flag = false;
                    System.out.println("***---->\nStudent Id : " + info[0] +
                            "   Name : " + info[1] +
                            "   Program : " + info[2] +
                            "   Batch : " + info[3] +
                            "   CGPA : " + info[5]);
                    break;
                }
            }

            student.close();
        } catch (IOException e) {
            System.err.println("Student file read failed.(searchStudent)");
            e.printStackTrace();
        }

        if (flag) {
            System.out.println("Student Not Found! Please try again.");
        }
    }


    public static boolean isStudentIDValid(int id){

        String studentId = String.valueOf(id);
        try {
            FileReader student = new FileReader("files/students.txt");
            Scanner line = new Scanner(student);
            while (line.hasNextLine()) {
                String newLine = line.nextLine();
                String[] info = newLine.split(",");
                if (info[0].equals(studentId)) {
                   return true;
                }
            }

            student.close();
        } catch (IOException e) {
            System.err.println("Student file read failed.(searchStudent)");
            throw new RuntimeException(e);
        }

        return false;

    }

    public static boolean isValidName(String name){

        name = name.trim();
        name = name.toLowerCase();

        if(name.isEmpty() || name.length()<3){
            return false;
        }


        for(int i = 0 ; i<name.length() ;  i++){

            char ch = name.charAt(i);

                if((ch < 'a' || ch > 'z') && ch != ' '){
                    return false;
                }



        }

        return true;
    }

    public  static  int findLastStudentId(){
        int lastId = -1;
        try{
            FileReader file = new FileReader("files/students.txt");
            Scanner line = new Scanner(file);

            while(line.hasNextLine()){
                String newLine = line.nextLine();
                String[] info = newLine.split(",");

                if(info.length > 2){
                    try{
                        lastId = Integer.parseInt(info[0]);
                    }catch (NumberFormatException e){
                        e.printStackTrace();
                        System.err.println("Invalid to find last Student id.");
                    }

                }


            }

            line.close();
            file.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.err.println("Student file not found.");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Student file read failed.");
        }

        return lastId;

    }





}
