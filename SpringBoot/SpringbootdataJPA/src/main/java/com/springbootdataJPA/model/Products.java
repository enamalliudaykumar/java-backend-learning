package com.springbootdataJPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity

@Table(name = "PRODUCT_DETAILS")
public class Products {
	
	public Products() {
		super();
	}

	public int getPRODUCT_ID() {
		return PRODUCT_ID;
	}

	public void setPRODUCT_ID(int pRODUCT_ID) {
		PRODUCT_ID = pRODUCT_ID;
	}

	public String getPRODUCT_NAME() {
		return PRODUCT_NAME;
	}

	public void setPRODUCT_NAME(String pRODUCT_NAME) {
		PRODUCT_NAME = pRODUCT_NAME;
	}

	public double getPRODUCT_PRICE() {
		return PRODUCT_PRICE;
	}

	public void setPRODUCT_PRICE(double pRODUCT_PRICE) {
		PRODUCT_PRICE = pRODUCT_PRICE;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int PRODUCT_ID;
	
	private String PRODUCT_NAME;
	
	private double PRODUCT_PRICE;

	public Products(String pRODUCT_NAME, double pRODUCT_PRICE) {
		super();
		PRODUCT_NAME = pRODUCT_NAME;
		PRODUCT_PRICE = pRODUCT_PRICE;
	}

	public Products(int pRODUCT_ID, String pRODUCT_NAME, double pRODUCT_PRICE) {
		super();
		PRODUCT_ID = pRODUCT_ID;
		PRODUCT_NAME = pRODUCT_NAME;
		PRODUCT_PRICE = pRODUCT_PRICE;
	}
	
	
	

}
