package booktracker;

import java.util.Scanner;

public class App {

    static Scanner sc = new Scanner(System.in);
    static DataHandler dh;

    public static void main(String[] args) throws Exception {
        dh = new DataHandler();
        System.out.println("BookTracker started.");
        showMenu();
    }

    static void showMenu() throws Exception {
        int option = -1;
        while (option != 0) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("[1] Add user");
            System.out.println("[2] Reading habits of a user");
            System.out.println("[3] Rename a book");
            System.out.println("[4] Delete a habit entry");
            System.out.println("[5] Average age");
            System.out.println("[6] User count for a book");
            System.out.println("[7] Pages read in total");
            System.out.println("[8] Users with multiple books");
            System.out.println("[9] Add Name column");
            System.out.println("[0] Exit");
            System.out.print("> ");
            option = Integer.parseInt(sc.nextLine());
            handleOption(option);
        }
    }

    static void handleOption(int option) throws Exception {
        switch (option) {
            case 1:
                System.out.print("ID: ");    int id  = Integer.parseInt(sc.nextLine());
                System.out.print("Age: ");   int age = Integer.parseInt(sc.nextLine());
                System.out.print("Gender: "); String g = sc.nextLine();
                dh.addUser(id, age, g);
                break;
            case 2:
                System.out.print("User ID: ");
                dh.getHabits(Integer.parseInt(sc.nextLine()));
                break;
            case 3:
                System.out.print("Old title: "); String ot = sc.nextLine();
                System.out.print("New title: "); String nt = sc.nextLine();
                dh.renameBook(ot, nt);
                break;
            case 4:
                System.out.print("Habit ID: ");
                dh.deleteHabit(Integer.parseInt(sc.nextLine()));
                break;
            case 5:  dh.avgAge();           break;
            case 6:
                System.out.print("Book: ");
                dh.userCountForBook(sc.nextLine());
                break;
            case 7:  dh.totalPagesRead();   break;
            case 8:  dh.multiBookUsers();   break;
            case 9:  dh.addNameCol();       break;
            case 0:  System.out.println("Closing app."); break;
            default: System.out.println("Not a valid option.");
        }
    }
}
