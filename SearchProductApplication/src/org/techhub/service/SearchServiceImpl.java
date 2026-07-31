package org.techhub.service;

import org.techhub.model.Product;

public class SearchServiceImpl implements SearchService {

	@Override
	public void search(Product p[], String name) {

		boolean flag = false;

		for (int i = 0; i < p.length; i++) {

			if (p[i].getName().equalsIgnoreCase(name)) {

				System.out.println("Product Found : "
						+ p[i].getName() + " - "
						+ p[i].getPrice());

				flag = true;
				break;
			}
		}

		if (!flag) {
			System.out.println("Product Not Found");
		}
	}
}