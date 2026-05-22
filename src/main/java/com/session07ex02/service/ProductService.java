package com.session07ex02.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String productName) {
        System.out.println("SERVICE: Đang thêm sản phẩm: " + productName);
        System.out.println("SERVICE: Thêm sản phẩm thành công!");
    }

    public void updateProduct(String productName) {
        System.out.println("SERVICE: Đang cập nhật sản phẩm: " + productName);
    }

    public void deleteProduct(String productName) {
        System.out.println("SERVICE: Đang xóa sản phẩm: " + productName);
    }
}
