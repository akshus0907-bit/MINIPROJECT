package org.techhub.client;

import java.util.Scanner;

import org.techhub.model.Products;
import org.techhub.service.ProductService;
import org.techhub.service.ProductServiceImpl;

public class ProductsApplication {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = in.nextInt();

        Products p[] = new Products[n];

        for (int i = 0; i < n; i++) {

            p[i] = new Products();

            System.out.print("Enter Product Id: ");
            p[i].setId(in.nextInt());

            in.nextLine();

            System.out.print("Enter Product Name: ");
            p[i].setName(in.nextLine());

            System.out.print("Enter Product Price: ");
            p[i].setPrice(in.nextInt());
        }

        ProductService ps = new ProductServiceImpl();
        ps.findMinMax(p);

        in.close();
    }
}