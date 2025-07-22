package Superior.phoneshop.serviceImpl;

import org.springframework.stereotype.Service;

import Superior.phoneshop.dto.ProductImportDTO;
import Superior.phoneshop.entity.Product;
import Superior.phoneshop.exception.ResourceNotFoundException;
import Superior.phoneshop.mapper.ProductMapper;
import Superior.phoneshop.repository.ProductImportHistoryRepository;
import Superior.phoneshop.repository.ProductRepository;
import Superior.phoneshop.service.ProductService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService{
	
	private final ProductRepository productRepository;
	private final ProductImportHistoryRepository importHistoryRepository;
	private final ProductMapper productMapper;

	@Override
	public Product create(Product product) {
		String name = "%s %s"
				.formatted(product.getModel().getName(), product.getColor().getName());
		product.setName(name);
		return productRepository.save(product);
	}

	@Override
	public Product getById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product", id));
	}

	@Override
	public void importProduct(ProductImportDTO importDTO) {
		//update available product unit
		Product product = getById(importDTO.getProductId());
		Integer availableUnit = 0;
		if (product.getAvailableUnit() != null) {
			availableUnit = product.getAvailableUnit();
		}
		product.setAvailableUnit(availableUnit + importDTO.getImportUnit());
		productRepository.save(product);
	}
	
//	if(importDTO.getImportUnit() == null) {
//	throw new API_Exception(HttpStatus.BAD_REQUEST, "Import unit can't be null");
//}
////update available product unit
//Product product = getById(importDTO.getProductId());
//
//Integer currentAvailableUnit = product.getAvailableUnit();
//if (currentAvailableUnit == null) {
//	currentAvailableUnit = 0;
//}
//
//Integer availableUnit = currentAvailableUnit + importDTO.getImportUnit();
//product.setAvailableUnit(availableUnit);
//productRepository.save(product);
//
////save product import history
//ProductImportHistory importHistory = productMapper.toProductImportHistory(importDTO, product);
//importHistoryRepository.save(importHistory);
}
