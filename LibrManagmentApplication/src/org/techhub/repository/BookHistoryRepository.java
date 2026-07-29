package org.techhub.repository;

import org.techhub.model.BookHistoryModel;

public interface BookHistoryRepository {

    boolean addHistory(BookHistoryModel model);

    BookHistoryModel[] getHistory();
}