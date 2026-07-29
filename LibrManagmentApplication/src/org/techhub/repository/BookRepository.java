package org.techhub.repository;

import org.techhub.model.BookModel;

public interface BookRepository {

	// Add New Book
	public boolean isAddNewBook(BookModel model);

	// View All Books
	public BookModel[] getAllBooks();

	// Search Book
	public BookModel searchBook(String name);

	// Update Book
	public boolean updateBook(String oldName, BookModel model);

	// Delete Book
	public boolean deleteBook(String name);

}