package org.techhub.repository;

import org.techhub.model.ReserveBookModel;

public interface ReserveBookRepository {

    boolean reserveBook(ReserveBookModel model);

    ReserveBookModel[] getReservedBooks();

}