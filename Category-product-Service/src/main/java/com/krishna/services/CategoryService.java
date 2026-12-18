package com.krishna.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.krishna.entity.category.CategoryEntity;
import com.krishna.entity.product.ProductEntity;
import com.krishna.repository.category.CategoryRepository;
import com.krishna.request.CategoryRequest;
import com.krishna.request.ProductRequest;

@Service
public class CategoryService {

	@Autowired
	CategoryRepository categoryRepo;

	public String saveCategory(CategoryRequest categoryRequest) {
		CategoryEntity categoryEntity = new CategoryEntity();

		categoryEntity.setName(categoryRequest.getName());
		categoryEntity.setStatus(categoryRequest.getStatus());
		categoryEntity.setCat_desc(categoryRequest.getCat_desc());

		List<ProductRequest> products = categoryRequest.getProducts();

		List<ProductEntity> productForEntity = new ArrayList<ProductEntity>();

		for (ProductRequest productReq : products) {

			ProductEntity entity = new ProductEntity();

			entity.setName(productReq.getName());
			entity.setProd_desc(productReq.getProd_desc());
			entity.setPrice(productReq.getPrice());
			entity.setStatus(productReq.getStatus());

			// IMPORTANT: Set the parent category
			entity.setCategory(categoryEntity);

			productForEntity.add(entity);
		}

		categoryEntity.setProducts(productForEntity);

		CategoryEntity response = categoryRepo.save(categoryEntity);
		String message = null;
		if (response.getId() > 0) {
			message = " category create for " + response.getProducts().size() + " product and category id is "
					+ response.getId();
			System.out.println(message);
		}
		return message;
	}

}
