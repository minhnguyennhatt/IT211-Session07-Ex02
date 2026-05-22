package com.session07ex02.controller;

import com.session07ex02.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/add")
    public String addProduct() {
        productService.addProduct("Laptop Dell");
        return "Thêm sản phẩm thành công!";
    }

    @GetMapping("/products/update")
    public String updateProduct() {
        productService.updateProduct("Laptop Dell");
        return "Cập nhật sản phẩm thành công!";
    }
}
