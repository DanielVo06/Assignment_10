package Assignment_10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PersonList list = new PersonList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add student");
            System.out.println("2. Add teacher");
            System.out.println("3. Show list");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    Student s = new Student();
                    s.inputInfo();
                    list.addPerson(s);
                    break;
                case 2:
                    Teacher t = new Teacher();
                    t.inputInfo();
                    list.addPerson(t);
                    break;
                case 3:
                    list.displayList();
                    break;
                case 0:
                    System.out.println("End program.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}


