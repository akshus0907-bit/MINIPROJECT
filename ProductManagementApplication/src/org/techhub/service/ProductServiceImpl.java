package org.techhub.service;

import org.techhub.model.Products;

public class ProductServiceImpl implements ProductService {

    public void findMinMax(Products p[]) {

        Products max = p[0];
        Products min = p[0];

        for (int i = 1; i < p.length; i++) {

            if (p[i].getPrice() > max.getPrice()) {
                max = p[i];
            }

            if (p[i].getPrice() < min.getPrice()) {
                min = p[i];
            }
        }
       System.out.println("---------------------------------------------");
        System.out.println("Highest Price Product : " + max.getName());
        System.out.println("Lowest Price Product : " + min.getName());
    }
}