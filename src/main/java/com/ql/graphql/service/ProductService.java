package com.ql.graphql.service;

import com.ql.graphql.entity.Product;
import com.ql.graphql.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public List<Product> getProduct()
    {
        return productRepository.findAll();
    }

    public List<Product> getProductByType(String type)
    {
        return productRepository.findByType(type);
    }

    public Product updatePrice(int id,int price)
    {
        Product existing = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product Not Found " + id));
        existing.setPrice(price);
        return productRepository.save(existing);
    }

    public Product incPrice(int id, int percentage)
    {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product Not Found"));
        product.setPrice(product.getPrice() + (product.getPrice() * percentage) / 100);
        return productRepository.save(product);
    }


    public Product deleteById(int id)
    {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
        if(productRepository.findById(id).isEmpty())
        {
            return existing;
        }
        productRepository.deleteById(id);
        return existing;
    }

    public Product addProduct(String productName, String type ,int price, float weight, String modelNumber)
    {
        Product product = new Product();
        product.setProductName(productName);
        product.setType(type);
        product.setPrice(price);
        product.setWeight(weight);
        product.setModelNumber(modelNumber);
        return productRepository.save(product);

    }



}
