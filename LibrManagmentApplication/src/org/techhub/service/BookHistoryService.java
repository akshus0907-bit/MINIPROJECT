package org.techhub.service;

import org.techhub.model.BookHistoryModel;

public interface BookHistoryService {

    boolean addHistory(BookHistoryModel model);

    BookHistoryModel[] getHistory();
}