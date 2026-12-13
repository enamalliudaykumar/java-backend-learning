package com.springbootdataJPA.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springbootdataJPA.model.*;

import com.springbootdataJPA.dao.ProductsRepo;
import com.springbootdataJPA.model.Products;

@Component

public class ProductService {

	@Autowired
	ProductsRepo ProductsRepo;

	public void SavePrddetails() {

		Products prd = new Products("Rarer Rabbit", 2300);

		ProductsRepo.save(prd);

	}

	public Products getdatabyid() {

		Optional<Products> byId = ProductsRepo.findById(1);
		Products products = byId.get();
		return products;

	}

	public List<Products> getAllProducts() {
		return ProductsRepo.findAll();
	}

	public void deleteProduct() {
		Products prd = new Products(1, null,0);
		ProductsRepo.delete(prd);
		
		
	}
	
	public void updateProduct() {
		 Products products = ProductsRepo.findById(1).get();
		 products.setPRODUCT_NAME("I Phone 16");
		 ProductsRepo.save(products);
	}

}
