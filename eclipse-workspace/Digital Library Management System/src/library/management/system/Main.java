package library.management.system;

import java.util.Scanner;

public class Main {
	    public static void main(String[] args) {
	        Library library = new Library();
	        Admin admin = new Admin(library);
	        User user = new User(library);

	        Scanner sc = new Scanner(System.in);
	        int choice;

	        while (true) {
	            System.out.println("\n--- Library Management System ---");
	            System.out.println("1. Admin");
	            System.out.println("2. User");
	            System.out.println("3. Exit");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.println("1. Add Book");
	                    System.out.println("2. Remove Book");
	                    System.out.println("3. View Books");
	                    int adminChoice = sc.nextInt();

	                    if (adminChoice == 1) {
	                        System.out.print("Enter Book ID: ");
	                        int id = sc.nextInt();
	                        sc.nextLine();
	                        System.out.print("Enter Title: ");
	                        String title = sc.nextLine();
	                        System.out.print("Enter Author: ");
	                        String author = sc.nextLine();

	                        admin.addBook(new Book(id, title, author));
	                    } else if (adminChoice == 2) {
	                        System.out.print("Enter Book ID to remove: ");
	                        admin.removeBook(sc.nextInt());
	                    } else if (adminChoice == 3) {
	                        admin.viewBooks();
	                    }
	                    break;

	                case 2:
	                    System.out.println("1. View Books");
	                    System.out.println("2. Issue Book");
	                    System.out.println("3. Return Book");
	                    int userChoice = sc.nextInt();

	                    if (userChoice == 1) {
	                        user.viewBooks();
	                    } else if (userChoice == 2) {
	                        System.out.print("Enter Book ID: ");
	                        user.issueBook(sc.nextInt());
	                    } else if (userChoice == 3) {
	                        System.out.print("Enter Book ID: ");
	                        user.returnBook(sc.nextInt());
	                    }
	                    break;

	                case 3:
	                    System.out.println("Thank you!");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }
	}