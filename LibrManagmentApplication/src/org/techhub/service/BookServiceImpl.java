package org.techhub.service;

import org.techhub.model.BookModel;
import org.techhub.repository.BookRepository;
import org.techhub.repository.BookRepositoryImpl;

public class BookServiceImpl implements BookService {

    BookRepository bookRepo = new BookRepositoryImpl();

    @Override
    public boolean isAddNewBook(BookModel model) {

        if (model.getName().length() == 0 || model.getAuthor().length() == 0) {
            return false;
        }

        return bookRepo.isAddNewBook(model);
    }

    @Override
    public BookModel[] getAllBooks() {
        return bookRepo.getAllBooks();
    }

    @Override
    public BookModel searchBook(String name) {
        return bookRepo.searchBook(name);
    }

    @Override
    public boolean updateBook(String oldName, BookModel model) {

        if (model.getName().length() == 0 || model.getAuthor().length() == 0) {
            return false;
        }

        return bookRepo.updateBook(oldName, model);
    }

    @Override
    public boolean deleteBook(String name) {
        return bookRepo.deleteBook(name);
    }

}