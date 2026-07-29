package org.techhub.repository;

import org.techhub.model.BookModel;

public class BookRepositoryImpl implements BookRepository {

	private static BookModel books[] = new BookModel[100];
	private static int index = 0;
	
    

    @Override
    public boolean isAddNewBook(BookModel model) {
    	model.setName(model.getName().trim());
        model.setAuthor(model.getAuthor().trim());

        if (index < books.length) {
            books[index] = model;
            index++;
            return true;
        }

        return false;
    }

    @Override
    public BookModel[] getAllBooks() {
        return books;
    }

    @Override
    public BookModel searchBook(String name) {
    	name = name.trim();

        for (int i = 0; i < index; i++) {

            if (books[i].getName().equalsIgnoreCase(name)) {
                return books[i];
            }
        }

        return null;
    }

    @Override
    public boolean updateBook(String oldName, BookModel model) {

        oldName = oldName.trim();

        model.setName(model.getName().trim());
        model.setAuthor(model.getAuthor().trim());

        for (int i = 0; i < index; i++) {

            if (books[i].getName().equalsIgnoreCase(oldName)) {

                books[i] = model;
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteBook(String name) {
    	name = name.trim();

        for (int i = 0; i < index; i++) {

            if (books[i].getName().equalsIgnoreCase(name)) {

                for (int j = i; j < index - 1; j++) {

                    books[j] = books[j + 1];
                }

                books[index - 1] = null;
                index--;

                return true;
            }
        }

        return false;
    }
}