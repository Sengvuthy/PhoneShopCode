package Superior.phoneshop.service;

import Superior.phoneshop.dto.ProductImportDTO;
import Superior.phoneshop.entity.Product;

public interface ProductService {

	Product create(Product product);
	Product getById(Long id);
	
	void importProduct(ProductImportDTO importDTO);
}
