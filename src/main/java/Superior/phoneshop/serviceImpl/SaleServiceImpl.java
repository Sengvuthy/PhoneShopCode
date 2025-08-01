package Superior.phoneshop.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import Superior.phoneshop.dto.ProductSaleDTO;
import Superior.phoneshop.dto.SaleDTO;
import Superior.phoneshop.entity.Product;
import Superior.phoneshop.entity.Sale;
import Superior.phoneshop.entity.SaleDetail;
import Superior.phoneshop.exception.API_Exception;
import Superior.phoneshop.exception.ResourceNotFoundException;
import Superior.phoneshop.repository.ProductRepository;
import Superior.phoneshop.repository.SaleDetailRepository;
import Superior.phoneshop.repository.SaleRepository;
import Superior.phoneshop.service.ProductService;
import Superior.phoneshop.service.SaleService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SaleServiceImpl implements SaleService{
	
	private final ProductService productService;
	private final ProductRepository productRepository;
	private final SaleRepository saleRepository;
	private final SaleDetailRepository saleDetailRepository;
	
	@Override
	public void sell(SaleDTO saleDTO) {

		List<Long> productIds = saleDTO.getProducts().stream()
				.map(ProductSaleDTO::getProductId)
				.toList();
		// validate Product
		productIds.forEach(productService::getById);
		
		List<Product> products = productRepository.findAllById(productIds);
		Map<Long, Product> productMap = products.stream()
				.collect(Collectors.toMap(Product::getId, Function.identity()));
		
		// Validate Stock
		saleDTO.getProducts()
			.forEach(ps -> {
				Product product = productMap.get(ps.getProductId());
				if(product.getAvailableUnit() < ps.getNumberOfUnit()) {
					throw new API_Exception(HttpStatus.BAD_REQUEST, "Product [%s] is not enough in stock".formatted(product.getName()));
				}
			});
		
		// Sale
		Sale sale = new Sale();
		sale.setSoldDate(saleDTO.getSaleDate());
		saleRepository.save(sale);
		
		// Sale Detail
		saleDTO.getProducts().forEach(ps -> {
			Product product = productMap.get(ps.getProductId());
			SaleDetail saleDetail = new SaleDetail();
			saleDetail.setAmount(product.getSalePrice());
			saleDetail.setProduct(product);
			saleDetail.setSale(sale);
			saleDetail.setUnit(ps.getNumberOfUnit());
			saleDetailRepository.save(saleDetail);
			
			// Cut Stock
			Integer availableUnit = product.getAvailableUnit() - ps.getNumberOfUnit();
			product.setAvailableUnit(availableUnit);
			productRepository.save(product);
		});
	}
	
	private void validate(SaleDTO saleDTO) {
		saleDTO.getProducts().forEach(ps -> {
			Product product = productService.getById(ps.getProductId());
			if(product.getAvailableUnit() < ps.getNumberOfUnit()) {
				throw new API_Exception(HttpStatus.BAD_REQUEST, 
						"Product [%s] is not enought in stock"
						.formatted(product.getName()));
			}
		});
	}
	
	private void saveSale(SaleDTO saleDTO) {
		Sale sale = new Sale();
		sale.setSoldDate(saleDTO.getSaleDate());
		saleRepository.save(sale);
		
		//Sale Detail
		saleDTO.getProducts().forEach(ps -> {
			SaleDetail saleDetail = new SaleDetail();
			saleDetail.setAmount(null);	
		});
	}

	@Override
	public Sale getById(Long saleId) {
		return saleRepository.findById(saleId)
				.orElseThrow(() -> new ResourceNotFoundException("Sale", saleId));
	}

	@Override
	public void cancelSale(Long saleId) {
		//Update sale status
		Sale sale = getById(saleId);
		sale.setActive(false);
		saleRepository.save(sale);
		
		//Update stock
		List<SaleDetail> saleDetails = saleDetailRepository.findBySaleId(saleId);
		List<Long> productIds = saleDetails.stream()
				.map(sd -> sd.getProduct().getId())
				.toList();
		
		List<Product> products = productRepository.findAllById(productIds);
		Map<Long, Product> productMap = products.stream()
				.collect(Collectors.toMap(Product::getId, Function.identity()));
		
		saleDetails.forEach(sd -> {
			Product product = productMap.get(sd.getProduct().getId());
			product.setAvailableUnit(product.getAvailableUnit() + sd.getUnit());
			productRepository.save(product);
		});
	}
}
