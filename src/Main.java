import java.util.Scanner;
import library.Operations;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        System.out.println();
        System.out.println();
        System.out.println("    LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==================================");
        System.out.println();

        while (true) {
            System.out.println("\t1 . Add Book\n\t2 . Remove Book\n\t3 . Borrow Book\n\t4 . Return Book\n\t5 . Search Book\n\t6 . Display all Books\n\t7 . Display Available Books\n\t8 . Display Borrowed Books\n\t9 . Exit\n");
            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            if (choice == 1) {
                Operations.addBooks();
                System.out.println();
            }

            else if (choice == 2) {
                Operations.removeBook();
                System.out.println();
            }

            else if (choice == 3) {
                Operations.borrowBook();
                System.out.println();
            }

            else if (choice == 4) {
                Operations.returnBook();
                System.out.println();
            }

            else if (choice == 5){
                Operations.searchBook();
                System.out.println();
            }

            else if (choice == 6) {
                Operations.displayAll();
                System.out.println();
            }

            else if (choice == 7) {
                Operations.availableBooks();
                System.out.println();
            }

            else if (choice == 8) {
                Operations.borrowedBooks();
                System.out.println();
            }

            else if (choice == 9) {
                System.out.println();
                System.out.println("Thank you ! Visit and read again ... ");
                System.out.println();
                break;
            }

            else {
                System.out.println("Invalid choice ! Please try again");
                System.out.println();
            }
        }
    }
}
