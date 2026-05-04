package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repo.ProductRepo;
import com.example.demo.model.Product;
import com.example.demo.paylod.ResourceNotFoundException;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepo productRepo;

    @Override
    public Product create(Product p) {
        return productRepo.save(p);
    }

    @Override
    public List<Product> list() {
        return productRepo.findAll();
    }

    @Override
    public Product retrieve(int id) {
        return productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
    }

    @Override
    public Product update(Product p, int id) {

        Product existing = productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        existing.setName(p.getName());
        existing.setPrice(p.getPrice());
        existing.setQty(p.getQty());

        return productRepo.save(existing);
    }

    @Override
    public void destroy(int id) {

        Product existing = productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        productRepo.deleteById(id);
    }
}