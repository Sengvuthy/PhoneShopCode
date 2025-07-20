package Superior.phoneshop.serviceImpl;

import org.springframework.stereotype.Service;

import Superior.phoneshop.entity.Product;
import Superior.phoneshop.exception.ResourceNotFoundException;
import Superior.phoneshop.repository.ProductRepository;
import Superior.phoneshop.service.ProductService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService{
	
	private final ProductRepository productRepository;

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

}
