package classes;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class AdminOfficer {

    Scanner sc = new Scanner(System.in);
    private final Map<String, String> users = new HashMap<>(); // read username and password from ("files/users.txt") and
    // store in Map (users) username , password for checking login process.
    Courses courses = new Courses();

    public AdminOfficer() {
        loadUsers(); // when code run it update <Map> users.
    }

    // when the code run the loadUsers method update <Map> users details.
    void loadUsers() {
        try {
            FileReader user = new FileReader("files/users.txt");
            Scanner line = new Scanner(user);
            while (line.hasNextLine()) {
                String newLine = line.nextLine();
                String[] usernamePassword = newLine.split(",");
                if (usernamePassword.length == 2) {
                    users.put(usernamePassword[0], usernamePassword[1]);
                }
            }
            line.close();
        } catch (IOException e) {
            System.err.println("Admin file not Found.");
            e.printStackTrace();
            sc.nextLine();
        }
    }


    // adding new admin officer
    public void addAdminOffice() {
        System.out.println("\n---- New Admin Officer Adding Process ----");
        System.out.print("Enter Username : ");
        String username = sc.nextLine();
        // check username already exists or not
        if (users.containsKey(username)) {
            System.out.println("This username already exists! Please choose a different username.");
            return;
        }
        System.out.print("Enter Password : ");
        String password = sc.nextLine();
        try {
            FileWriter addAdmin = new FileWriter("files/users.txt", true);
            addAdmin.write(username + "," + password + "\n");
            users.put(username, password);
            System.out.println("Add new admin officer successfully.");
            addAdmin.close();

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Admin File Not found.");
            sc.nextLine();
        }
    }


    // login
    public boolean login() {
        while(true){
            System.out.println("\n---- LOGIN ----");
            System.out.print("Enter your username : ");
            String username = sc.nextLine();
            System.out.print("Enter your password : ");
            String password = sc.nextLine();

            if (users.containsKey(username) && users.get(username).equals(password)) {
                System.out.println("\nLogin Successful.");
                return true;
            } else {
                System.out.println("Invalid username or password! Please try again.");
            }
        }

    }


    // Main menu :
    public void menu() {
        while (true) {
            int choice = -1;
            try{
                System.out.println("\n--- Menu ---");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Assign Courses to Student");
                System.out.println("5. View Student Courses");
                System.out.println("6. Add New Course");
                System.out.println("7. View All Courses");
                System.out.println("8. Search Course By Course Code");
                System.out.println("9. Add New Admin Officer");
                System.out.println("10. Exit");
                System.out.print("Enter your choice : ");
                choice = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e){
                System.err.println("Invalid input!.Try again.");
                sc.nextLine();
            }


            switch (choice) {

                case 1:
                    Student.addStudent();
                    break;
                case 2:
                    Student.viewAllStudent();
                    break;
                case 3:

                    Student.searchStudent();
                    break;
                case 4 :
                    int id = 0;
                    try{
                        System.out.print("Enter the student id : ");
                        id = sc.nextInt();
                        sc.nextLine();
                    } catch (InputMismatchException e){
                        System.err.println("Invalid input !! try again.");
                    }

                    if(!Student.isStudentIDValid(id)){
                        System.out.println("This id is not valid! Try again.");
                    }
                    else {
                        AssignCourse.assignCourses(id);
                    }
                    break;
                case 5:
                    AssignCourse.viewStudentCourses();
                    break;

                case 6 :
                    Courses.addNewCourse();
                    break;

                case 7 :
                    Courses.viewAllCourses();
                    break;

                case 8:
                    System.out.print("Enter Course Code : ");
                    String code = sc.nextLine();
                    Courses.searchCourseByCourseCode(code);
                    break;

                case 9 :
                    addAdminOffice();
                    break;

                case 10 :
                    System.out.println("\n\n**** Logout ****\n");
                    return;

                default:
                    System.out.println("Invalid Choice! Please try again.");
                    break;
            }
        }
    }



}
