package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
	public class ProductService {

	    @Autowired
	    private ProductRepository repo;

	    public List<Product> getByCategory(String category) {
	        return repo.findByCategory(category);
	    }

	    public List<Product> getByPriceRange(double min, double max) {
	        return repo.findByPriceBetween(min, max);
	    }

	    public List<Product> getSortedProducts() {
	        return repo.findAllSortedByPrice();
	    }

	    public List<Product> getExpensiveProducts(double price) {
	        return repo.findExpensiveProducts(price);
}
}
