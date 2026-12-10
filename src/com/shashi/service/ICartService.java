package com.shashi.service;

public interface ICartService {
	public String updateProductToCart(String userId, String prodId, int prodQty);

	public int getProductCount(String userId, String prodId);

	public String removeProductFromCart(String userId, String prodId);
}

