package org.techhub.repository;

import org.techhub.model.ReserveBookModel;

public class ReserveBookRepositoryImpl implements ReserveBookRepository {

    private static ReserveBookModel reserve[] = new ReserveBookModel[100];
    private static int index = 0;

    @Override
    public boolean reserveBook(ReserveBookModel model) {

        if (index < reserve.length) {
            reserve[index] = model;
            index++;
            return true;
        }

        return false;
    }

    @Override
    public ReserveBookModel[] getReservedBooks() {

        return reserve;
    }

}