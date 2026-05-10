public class DateApp {
    private int choice;
    private String username;
    private String password;
    private boolean profileCreated = false;
    private boolean loggedIn = false;
    private String searchName;
    private String requestTime;
    private String requestOutcome;
    private String birthday;
    private String idNumber;
    private String relationshipStatus;

}
System.out.println("===WELCOME TO THE DATING APP===");


while(true){
    System.out.println("1. Register");
    System.out.println("2. Login");
    System.out.println("3. Create Profile");
    System.out.println("4. Search for Love");
    System.out.println("5. Request Date and Time");
    System.out.println("6. View Dates");
    System.out.println("7. View Request Outcomes");
    System.out.println("8. Exit");
    }

    System.out.println("Enter choice");
    String choice = input.nextLine();

    if(choice == 1){
        System.out.println("Enter name");
        String username = input.nextLine();

        System.out.println("Enter password");
        String pass = input.nextLine();
        System.out.println("Registration is successful");
        }
    else if(choice == 2){
        System.out.println("Enter username");
        String username = input.nextLine();

        System.out.println("Enter password");
        String password = input.nextLine();
        looedIn = true;
        System.out.println("Login Successful");
        }
    else if(choice == 3){
        if(loggedIn.equalsTrue){
        System.out.

println("Enter name");

String name = input.nextLine();
        }
                System.out.

println("Enter Age");

String age = input.nextLine();

        System.out.

println("Enter gender");

String gender = input.nextLine();

        System.out.

println("Enter hobbies");

String hobbies = input.nextLine();
boolean profile
created successfully;
        System.out.

println("Profile is created successfully");
        }else{
        System.out.println("please login first");
    }
    else if(choice == 4){
        if(profileCreated.equalsTrue){
            System.out.println("Searching for marches...");
        }
        System.out.println("Enter your favourite march");
        }
    else if(choice == 5){
        System.out.println("Make your prefered choice");
        String choice = input.nextLine();
        System.out.println("viewing all scheduled dates");

        }
    else if(choice == 6){
        System.out.println("")
        }