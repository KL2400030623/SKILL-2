package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Product;
import com.example.service.ProductService;

@RestController
public class ProductController {

@Autowired
private ProductService service;

@PostMapping("/add")
public Product add(@RequestBody Product p){
return service.save(p);
}

@GetMapping("/products")
public List<Product> getAll(){
return service.getAll();
}

@GetMapping("/product/{id}")
public Product get(@PathVariable int id){
return service.getById(id);
}

@DeleteMapping("/delete/{id}")
public String delete(@PathVariable int id){
service.delete(id);
return "Deleted";
}

}
