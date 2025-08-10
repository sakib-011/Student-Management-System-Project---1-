import classes.AdminOfficer;

public class Main {
    public static void main(String[] args) {


        while(true){
            AdminOfficer admin = new AdminOfficer();
            if (admin.login()) {
                admin.menu();
            }
        }



    }
}
