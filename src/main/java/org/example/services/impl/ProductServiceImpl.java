package org.example.services.impl;

import java.util.List;

import org.example.dtos.ProductDTO;
import org.example.services.ProductService;
import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public List<ProductDTO> getAll() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public ProductDTO save(@Valid ProductDTO product) {

        System.out.println(product);
        product.setId(100L);
        System.out.println(product);
        return product;
    }

    @Override
    public ProductDTO update(Long id, @Valid ProductDTO updatedProduct) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub

    }

}
