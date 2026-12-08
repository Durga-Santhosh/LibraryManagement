package com.LibraryManagement;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {

		System.out.println("Start The Library App ................");
		Scanner sc = new Scanner(System.in);
		LibraryService libraryService = new LibraryServiceImpl();
		boolean flag = true;
		while (true) {
			System.out.println("1.Create Book");

			System.out.println("2.Update Book");

			System.out.println("3.Delete Book");

			System.out.println("4.Display Book with Id");

			System.out.println("5.Display Books");

			System.out.println("6.Exit ?");
			System.out.println();

			System.out.println("Choose the option(1-6).........?");

			int choice = sc.nextInt();

			switch (choice) {
			case 1: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				System.out.println("enter book name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("enter book author");
				String aothor = sc.nextLine();
				System.out.println("enter price");
				double price = sc.nextDouble();
				System.out.println("enter year");
				int year = sc.nextInt();

				Book book = new Book(bookId, name, aothor, price, year);
				libraryService.createbook(book);
				break;
			}
			case 2: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				System.out.println("enter book name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("enter book author");
				String aothor = sc.nextLine();
				System.out.println("enter price");
				double price = sc.nextDouble();
				System.out.println("enter year");
				int year = sc.nextInt();

				libraryService.updateBook(bookId, name, aothor, price, year);
				break;

			}
			case 3: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				libraryService.deleteBook(bookId);
				break;
			}
			case 4: {
				System.out.println("enter book id");
				int bookId = sc.nextInt();
				libraryService.findByBookId(bookId);
				break;
			}
			case 5: {
				libraryService.findAllBooks();
				break;
			}
			case 6: {
				System.out.println("Thanks for coming visit again");
				flag = false;
				break;
			}
			default:
				System.out.println("Invalid choice choose again");
				break;
			}

		}

	}

}
