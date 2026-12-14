package com.sample.mvcappnew.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.mvcappnew.models.Product;
@Repository
public interface ProductsRepo extends JpaRepository<Product ,Integer> {
	

}
