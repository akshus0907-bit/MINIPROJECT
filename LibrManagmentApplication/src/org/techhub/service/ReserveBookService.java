package org.techhub.service;

import org.techhub.model.ReserveBookModel;

public interface ReserveBookService {

    boolean reserveBook(ReserveBookModel model);

    ReserveBookModel[] getReservedBooks();

}