package Superior.phoneshop.service;

import Superior.phoneshop.entity.Product;

public interface ProductService {

	Product create(Product product);
	Product getById(Long id);
}
