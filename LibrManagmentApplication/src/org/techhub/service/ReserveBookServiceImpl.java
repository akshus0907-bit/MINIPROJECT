package org.techhub.service;

import org.techhub.model.ReserveBookModel;
import org.techhub.repository.ReserveBookRepository;
import org.techhub.repository.ReserveBookRepositoryImpl;

public class ReserveBookServiceImpl implements ReserveBookService {

    ReserveBookRepository reserveRepo = new ReserveBookRepositoryImpl();

    @Override
    public boolean reserveBook(ReserveBookModel model) {

        if (model.getBookName().trim().length() == 0 ||
            model.getMemberEmail().trim().length() == 0) {

            return false;
        }

        return reserveRepo.reserveBook(model);
    }

    @Override
    public ReserveBookModel[] getReservedBooks() {

        return reserveRepo.getReservedBooks();
    }

}