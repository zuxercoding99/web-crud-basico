package org.example.services;

import java.util.List;

import org.example.dtos.ProductDTO;

import jakarta.validation.Valid;

public interface ProductService {

    List<ProductDTO> getAll();

    ProductDTO save(@Valid ProductDTO product);

    ProductDTO update(Long id, @Valid ProductDTO updatedProduct);

    void delete(Long id);

}
