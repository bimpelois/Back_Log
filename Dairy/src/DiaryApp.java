import java.util.Scanner;
public class DiaryApp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DiaryApp diaries = new DiaryApp();

        String choice = "";

        while (true) {

            System.out.println("\n== Diary Menu ==");
            System.out.println("1. Add diary");
            System.out.println("2. Unlock diary");
            System.out.println("3. Lock diary");
            System.out.println("4. Create entry");
            System.out.println("5. Update entry");
            System.out.println("6. Delete entry");
            System.out.println("7. Find diary by username");
            System.out.println("8. Delete diary");
            System.out.println("9. Exit");

            System.out.print("Make choice: ");
            choice = input.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                diaries.add(String username, String password);
            }

            else if (choice.equals("2")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                Diary diary = diaries.findByUsername(String username);

                if (diary != null) {
                    diary.unlockDiary(password);
                } else {
                    System.out.println("Diary not found");
                }
            }

            else if (choice.equals("3")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                if (diary != null) {
                    diary.lockDiary();
                } else {
                    System.out.println("Diary not found");
                }
            }

            else if (choice.equals("4")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                if (diary != null) {
                    System.out.print("Enter title: ");
                    String title = input.nextLine();

                    System.out.print("Enter body: ");
                    String body = input.nextLine();

                    diary.createEntry(title, body);
                } else {
                    System.out.println("Diary not found");
                }
            }

            else if (choice.equals("5")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                if (diary != null) {
                    System.out.print("Enter entry ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter new title: ");
                    String title = input.nextLine();

                    System.out.print("Enter new body: ");
                    String body = input.nextLine();

                    diary.updateEntry(id, title, body);
                } else {
                    System.out.println("Diary not found");
                }
            }

            else if (choice.equals("6")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                if (diary != null) {
                    System.out.print("Enter entry ID: ");
                    String id = input.nextLine();

                    diary.deleteEntry(id);
                } else {
                    System.out.println("Diary not found");
                }
            }

            else if (choice.equals("7")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                if (diary != null) {
                    System.out.println("Diary found for " + username);
                } else {
                    System.out.println("Diary not found");
                }
            }

            else if (choice.equals("8")) {
                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                diaries.delete(username, password);
            }

            else if (choice.equals("9")) {
                System.out.println("Program stopped");
            }

            else {
                System.out.println("Invalid choice");
            }
        }

    }

    private Diary findByUsername(String username) {
    }

    private void delete(String username, String password) {
    }


}

