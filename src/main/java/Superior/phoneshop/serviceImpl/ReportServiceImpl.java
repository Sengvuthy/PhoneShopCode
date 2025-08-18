package Superior.phoneshop.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import Superior.phoneshop.dto.ReportProductDTO;
import Superior.phoneshop.entity.Product;
import Superior.phoneshop.entity.SaleDetail;
import Superior.phoneshop.projection.ProductSold;
import Superior.phoneshop.repository.ProductRepository;
import Superior.phoneshop.repository.SaleDetailRepository;
import Superior.phoneshop.repository.SaleRepository;
import Superior.phoneshop.service.ReportService;
import Superior.phoneshop.spec.SaleDetailFilter;
import Superior.phoneshop.spec.SaleDetailSpec;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService{
	
	private final SaleRepository saleRepository;
	private final SaleDetailRepository saleDetailRepository;
	private final ProductRepository productRepository;
	
	@Override
	public List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate) {
		return saleRepository.findProductSold(startDate, endDate);
	}

	@Override
	public List<ReportProductDTO> getProductReport(LocalDate startDate, LocalDate endDate) {
		List<ReportProductDTO> list = new ArrayList<>();
		SaleDetailFilter detailFilter = new SaleDetailFilter();
		detailFilter.setStartDate(startDate);
		detailFilter.setEndDate(endDate);
		Specification<SaleDetail> spec = new SaleDetailSpec(detailFilter);
		List<SaleDetail> saleDetails = saleDetailRepository.findAll(spec);
		
		List<Long> productIds = saleDetails.stream()
				.map(sd -> sd.getProduct().getId())
				.toList();
		
		Map<Long, Product> productMap = productRepository.findAllById(productIds).stream()
				.collect(Collectors.toMap(Product::getId, Function.identity()));
		
		Map<Product, List<SaleDetail>> saleDetailMap = saleDetails.stream()
				.collect(Collectors.groupingBy(SaleDetail::getProduct));
		
		for(var entry: saleDetailMap.entrySet()) {
			Product product = productMap.get(entry.getKey().getId());
			List<SaleDetail> sdList = entry.getValue();
			
			//total unit
			Integer unit = sdList.stream().map(SaleDetail::getUnit)
					.reduce(0, (a,b) -> a+b);
			
			double totalAmount = sdList.stream()
					.mapToDouble(sd -> sd.getUnit() * sd.getAmount().doubleValue())
					.sum();
			
			ReportProductDTO reportDTO = new ReportProductDTO();
			reportDTO.setProductId(product.getId());
			reportDTO.setProductName(product.getName());
			reportDTO.setUnit(unit);
			reportDTO.setTotalAmount(BigDecimal.valueOf(totalAmount));
			list.add(reportDTO);
		}
		return list;
	}
}
