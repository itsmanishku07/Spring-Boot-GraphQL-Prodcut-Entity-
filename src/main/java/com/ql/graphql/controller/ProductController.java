package com.ql.graphql.controller;

import com.ql.graphql.entity.Product;
import com.ql.graphql.repository.ProductRepository;
import com.ql.graphql.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

//@RestController
//public class ProductController {
//
//    @Autowired
//    private ProductRepository productRepository;
//
//    @GetMapping("/product")
//    public List<Product> getProduct()
//    {
//        return productRepository.findAll();
//    }
//
//    @PostMapping("/product")
//    public List<Product> addProduct(@RequestBody Product product)
//    {
//        productRepository.save(product);
//        return productRepository.findAll();
//    }
//    @PostMapping("/products")
//    public List<Product> addProductMany(@RequestBody List<Product> products)
//    {
//        productRepository.saveAll(products);
//        return productRepository.findAll();
//    }
//
//    @GetMapping("/type/{type}")
//    public List<Product> getByType(@PathVariable String type)
//    {
//        return productRepository.findByType(type);
//    }
//
//    @PutMapping("/product")
//    public Optional<Product> updateById(@RequestBody Product p)
//    {
//        Optional<Product> product = productRepository.findById(p.getId());
//        if(product.isPresent())
//        {
////            p.setId(p.getId());
//            productRepository.save(p);
//        }
//        return productRepository.findById(p.getId());
//    }
//    @DeleteMapping("/product/delete/{id}")
//    public ResponseEntity<String> deleteProduct(@PathVariable int id)
//    {
//        if(productRepository.findById(id).isPresent())
//        {
//            productRepository.deleteById(id);
//            return ResponseEntity.status(200).body("Data Deleted");
//
//        }
//        return ResponseEntity.status(404).body("Data Record Not Found");
//
//    }
//}


@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductService service;

    @QueryMapping
    public List<Product> getProduct()
    {
        return productRepository.findAll();
    }

    @QueryMapping
    public List<Product> getByType(@Argument String type)
    {
        return productRepository.findByType(type);
    }

    @QueryMapping
    public Optional<Product> getById(@Argument int id)
    {
    	return productRepository.findById(id);
    }

    @MutationMapping
    public Product updatePrice(@Argument int id,   @Argument  int price)
    {
        return service.updatePrice(id,price);
    }

    @MutationMapping
    public Product incPriceByPercentage(@Argument int id, @Argument int percentage)
    {
        return service.incPrice(id,percentage);
    }

    @MutationMapping
    public Product deleteById(@Argument int id)
    {
        return service.deleteById(id);
    }

    @MutationMapping
    public Product addProduct(@Argument String productName, @Argument String type ,@Argument int price, @Argument float weight,@Argument String modelNumber)
    {
        return service.addProduct(productName,type,price,weight,modelNumber);
    }


}