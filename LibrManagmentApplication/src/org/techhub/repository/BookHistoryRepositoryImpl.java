package org.techhub.repository;

import org.techhub.model.BookHistoryModel;

public class BookHistoryRepositoryImpl implements BookHistoryRepository {

    private static BookHistoryModel history[] = new BookHistoryModel[100];
    private static int index = 0;

    @Override
    public boolean addHistory(BookHistoryModel model) {

        if (index < history.length) {

            history[index] = model;
            index++;

            return true;
        }

        return false;
    }

    @Override
    public BookHistoryModel[] getHistory() {

        return history;
    }

}