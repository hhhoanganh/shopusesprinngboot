package com.example.demo.Service;

import com.example.demo.Entity.Cart;
import com.example.demo.Entity.CartItem;
import com.example.demo.Entity.PageResponse;
import com.example.demo.Entity.Product;

import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {
    @GET("api/products")
    Call<PageResponse<Product>> getProducts(
        @Query("page") int page,
        @Query("size") int size
    );
    
    @GET("api/products/{id}")
    Call<Product> getProductById(@Path("id") long id);
    
    @POST("api/products")
    Call<Product> createProduct(@Body Product product);
    
    @POST("api/cart/add")
    Call<Cart> addToCart(@Body CartItem cartItem);
}