package com.LibraryManagement;

public interface LibraryService {

	void createbook(Book book);
	void updateBook(int bookId,String bookName,String author,double price,int year);
	void deleteBook(int bookId);
	void findByBookId(int bookId);
	void findAllBooks();
}
