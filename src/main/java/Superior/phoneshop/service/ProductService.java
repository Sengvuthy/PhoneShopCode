package Superior.phoneshop.service;

import java.math.BigDecimal;

import Superior.phoneshop.dto.ProductImportDTO;
import Superior.phoneshop.entity.Product;

public interface ProductService {

	Product create(Product product);
	Product getById(Long id);
	void importProduct(ProductImportDTO importDTO);
	void setSalePrice(Long productId, BigDecimal price);
	
	void validateStock(Long productId, Integer numberOfUnit);
}
