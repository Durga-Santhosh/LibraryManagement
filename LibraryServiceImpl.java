package com.LibraryManagement;

public class LibraryServiceImpl implements LibraryService {

	Book[] books = new Book[10];
	int count = 0;

	@Override
	public void createbook(Book book) {
		if (count < books.length) {
			books[count] = book;
			count++;
			System.out.println("Book Added Sucessfully");
		} else {
			System.out.println("Sorry Library ois full come other some other time !!");
			return;
		}

	}

	@Override
	public void updateBook(int bookId, String bookName, String author, double price, int year) {

		System.out.println("Request for Updating .........");

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				Book book = books[i];
				book.setBookName(bookName);
				book.setAuthor(author);
				book.setPrice(price);
				book.setYear(year);

				System.out.println("Update Sucessfully ...........");

				return;
			}
		}

	}

	@Override
	public void deleteBook(int bookId) {
		
		System.out.println("Request To delete ..........");
		
		for(int i=0;i<count;i++) {
			if(bookId==books[i].getBookId()) {
				for(int j=i;j<count-1;j++) {
					books[j]=books[j+1];
				}
				books[count-1]=null;
				count--;
				return;
			}
		}

	}

	@Override
	public void findByBookId(int bookId) {
		
		System.out.println("Request to find book by id");
		boolean flage=false;
		
		for(int i=0;i<count;i++) {
			if(bookId==books[i].getBookId()) {
				books[i].displayBook();
				flage=true;
				return;
			}
			
		}
		if (!flage) {
			System.out.println(" book not found please provide valid bookID");
		}

	}

	@Override
	public void findAllBooks() {
		
		System.out.println("request for diaplay all books");
		for (int i = 0; i < count; i++) {
			Book book = books[i];
			book.displayBook();
		}

	}

}
