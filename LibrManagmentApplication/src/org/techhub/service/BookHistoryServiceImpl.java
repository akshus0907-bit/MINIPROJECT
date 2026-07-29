package org.techhub.service;

import org.techhub.model.BookHistoryModel;
import org.techhub.repository.BookHistoryRepository;
import org.techhub.repository.BookHistoryRepositoryImpl;

public class BookHistoryServiceImpl implements BookHistoryService {

    BookHistoryRepository repo = new BookHistoryRepositoryImpl();

    @Override
    public boolean addHistory(BookHistoryModel model) {

        return repo.addHistory(model);
    }

    @Override
    public BookHistoryModel[] getHistory() {

        return repo.getHistory();
    }

}