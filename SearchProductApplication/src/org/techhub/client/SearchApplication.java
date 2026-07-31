package org.techhub.client;

import java.util.Scanner;

import org.techhub.model.Product;
import org.techhub.service.SearchService;
import org.techhub.service.SearchServiceImpl;

public class SearchApplication {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);

		System.out.print("Enter number of products: ");
		int n = in.nextInt();

		Product p[] = new Product[n];

		for (int i = 0; i < n; i++) {

			p[i] = new Product();

			System.out.print("Enter Product Id: ");
			p[i].setId(in.nextInt());

			System.out.print("Enter Product Name: ");
			p[i].setName(in.next());

			System.out.print("Enter Product Price: ");
			p[i].setPrice(in.nextInt());
		}

		System.out.print("Enter Product Name to Search: ");
		String name = in.next();

		SearchService ss = new SearchServiceImpl();
		ss.search(p, name);

		in.close();
	}
}