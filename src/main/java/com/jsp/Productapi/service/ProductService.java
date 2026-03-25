package com.jsp.Productapi.service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jsp.Productapi.entity.Product;
import com.jsp.Productapi.repository.ProductRepo;
@Service
public class ProductService {
	@Autowired
    ProductRepo repo;

    public Map<String,Object> addProduct(Product product)
    {
        if(repo.existsByName(product.getName()))
            throw new IllegalArgumentException(product.getName()+"Alerady exists");
        repo.save(product);
        return Map.of("message","Product Added Successfully","product", product);
    }
    
    public Map<String,Object> getProducts(int page, int size,String sortby,boolean desc){
    	List<Product> products =repo.findAll(
    			PageRequest.of(page-1, size, desc ? Sort.by(sortby).descending() :
    				Sort.by(sortby).ascending())).getContent();
    	if(products.isEmpty())
    		throw new NoSuchElementException("No Products Present");
    	return Map.of("message", "Products found", "Products",products);
    }
    public Map<String,Object> getById(Long id){
    	Product product=repo.findById(id).orElseThrow(()->new NoSuchElementException("NO Products with Id:" +id));
    			return Map.of("message","Product Found", "products",product);
    }
	public Map<String, Object> getByName(String name) {
		Product product=repo.findByName(name).orElseThrow(()->new NoSuchElementException("NO Products with Name:" +name));
		return Map.of("message","Product Found", "products",product);
	}
	public Map<String, Object> getByCategory(String category) {
		List<Product> products =repo.findByCategory(category);
		if(products.isEmpty())
			throw new NoSuchElementException("No Products Present");
		return Map.of("message","Product Found", "products",products);
	}
	
	public void deleteById(Long id) {
		repo.findById(id).orElseThrow(()-> new NoSuchElementException("No Product present with Id:"+id));
		repo.deleteById(id);	
		
	}

	public Map<String, Object> updateCompletely(Long id, Product product) {
		repo.findById(id).orElseThrow(()->new NoSuchElementException("No products with Id:"+id));
		product.setId(id);
		 repo.save(product);
	        return Map.of("message","Product Updated Successfully","product", product);
		
	}
	public Map<String, Object> partialUpdate(Long id, Product product) {
		Product oldProduct=repo.findById(id).orElseThrow(()->new NoSuchElementException("No products with Id:"+id));
		if(product.getName()!=null)
			oldProduct.setName(product.getName());
		if(product.getPrice()!=null)
			oldProduct.setPrice(product.getPrice());
		if(product.getDescription()!=null)
			oldProduct.setDescription(product.getDescription());
		if(product.getCategory()!=null)
			oldProduct.setCategory(product.getCategory());
		if(product.getImagelink()!=null)
			oldProduct.setImagelink(product.getImagelink());
		repo.save(oldProduct);
		return Map.of("message","Product Updated Successfully","product", oldProduct);
			
		}
		
		
	}
	

