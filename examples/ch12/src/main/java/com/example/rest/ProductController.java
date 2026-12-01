package com.example.rest;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping("/{id}")
    public EntityModel<ProductResponse> getProduct(@PathVariable Long id) {
        ProductResponse product = new ProductResponse(id, "Sample Product"); // 조회했다고 가정

        return EntityModel.of(product,
                linkTo(methodOn(ProductController.class).getProduct(id)).withSelfRel(),
                linkTo(methodOn(ProductController.class).getAllProducts()).withRel("all-products"));
    }

    @GetMapping
    public CollectionModel<ProductResponse> getAllProducts() {
        List<ProductResponse> list = List.of(
                new ProductResponse(1L, "Product 1"),
                new ProductResponse(2L, "Product 2"));

        return CollectionModel.of(list,
                linkTo(methodOn(ProductController.class).getAllProducts()).withSelfRel());
    }
}
