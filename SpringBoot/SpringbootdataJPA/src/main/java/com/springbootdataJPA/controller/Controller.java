package com.springbootdataJPA.controller;

import com.springbootdataJPA.dao.ProductsRepo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springbootdataJPA.model.Products;
import com.springbootdataJPA.service.ProductService;

@RestController
public class Controller {

	private final ProductsRepo productsRepo;
	@Autowired
	ProductService ProductService;

	Controller(ProductsRepo productsRepo) {
		this.productsRepo = productsRepo;
	}

	@GetMapping("SaveEmpData")
	public String SaveEmployeeDetails() {

		ProductService.SavePrddetails();
		return "Employee Details Saved Sucessfully";
	}
	
	@GetMapping("findbyid")
	public Products findbyid() {

		Products getdatabyid = ProductService.getdatabyid();
		return getdatabyid;

	}
	
	@GetMapping("findall")
	public List<Products> findall() {

		List<Products> allProducts = ProductService.getAllProducts();
		return allProducts;
	}
	
	@GetMapping("update")
	public String updateProduct() {
		ProductService.updateProduct();
		return "Product Details Updated Sucessfully";
	}

	@GetMapping("delete")
	public String deletePrpoduct() {
		ProductService.deleteProduct();
		return "Product details deleted sucessfullt";
	}
	
	@GetMapping("jplbyid")
	public Products jplselectbyid() {
		Products getdatabyidjpl = productsRepo.getdatabyidjpl(2);
		return getdatabyidjpl;
	}

	
	@GetMapping("sqlbyname")
	public Products sqlselect() {
		Products getdatabynamesql = productsRepo.getdatabynamesql("Rarer Rabbit");
		return getdatabynamesql;
	}
	
}
