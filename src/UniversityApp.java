import java.util.ArrayList;
import java.util.Scanner;

public class UniversityApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Person> list = new ArrayList<>();

        list.add(new Student("Yerrasyl", 17, 3.1));
        list.add(new Teacher("Syrym", 30, "Java"));

        int choice;

        do {
            System.out.println("\n1. Show all");
            System.out.println("2. Show work");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                for (Person p : list) {
                    p.showInfo();

                    if (p instanceof Student) {
                        System.out.println("This is Student");
                    } else if (p instanceof Teacher) {
                        System.out.println("This is Teacher");
                    }
                    System.out.println();
                }
            }

            if (choice == 2) {
                for (Person p : list) {
                    p.work(); // polymorphism
                }
            }

        } while (choice != 0);

        System.out.println("Program ended");
    }
}
