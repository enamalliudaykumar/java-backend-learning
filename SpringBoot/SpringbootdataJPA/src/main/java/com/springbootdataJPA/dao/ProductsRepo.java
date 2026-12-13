package com.springbootdataJPA.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.springbootdataJPA.model.Products;

public interface ProductsRepo extends JpaRepository<Products, Integer> {
	
	
	/*
	 * below is used for the JPQl syntax
	 */
	@Query("SELECT  P FROM Products P WHERE P.PRODUCT_ID=:id")
	public Products getdatabyidjpl(int id);
	
	
	@Query(nativeQuery = true, value = "SELECT * FROM PRODUCT_DETAILS WHERE PRODUCT_NAME=:Name")
	public Products getdatabynamesql(String Name);

}
