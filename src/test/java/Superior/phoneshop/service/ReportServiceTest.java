package Superior.phoneshop.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anySet;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import Superior.phoneshop.dto.report.ExpenseReportDTO;
import Superior.phoneshop.entity.Product;
import Superior.phoneshop.entity.ProductImportHistory;
import Superior.phoneshop.repository.ProductImportHistoryRepository;
import Superior.phoneshop.repository.ProductRepository;
import Superior.phoneshop.repository.SaleDetailRepository;
import Superior.phoneshop.repository.SaleRepository;
import Superior.phoneshop.serviceImpl.ReportServiceImpl;
import Superior.phoneshop.spec.ProductImportHistorySpec;
import phoneshop.util.ReportTestHelper;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

	@Mock
	private SaleRepository saleRepository;
	@Mock
	private SaleDetailRepository saleDetailRepository;
	@Mock
	private ProductRepository productRepository;
	@Mock
	private ProductImportHistoryRepository productImportHistoryRepository;
	
	private ReportService reportService;
	
	@BeforeEach
	public void setup() {
		reportService = new ReportServiceImpl(saleRepository, saleDetailRepository,
				productRepository, productImportHistoryRepository);
	}
	
	@Test
	public void tetGetExpenseReport() {
		//given
		List<ProductImportHistory> importHistories = ReportTestHelper.getProductImportHistories();
		List<Product> products = ReportTestHelper.getProducts();
		//when
		when(productImportHistoryRepository.findAll(Mockito.any(ProductImportHistorySpec.class)))
		.thenReturn(importHistories);
		
		when(productRepository.findAllById(anySet())).thenReturn(products);
		
		List<ExpenseReportDTO> expenseReports = reportService.getExpenseReport(LocalDate.now().minusMonths(1), LocalDate.now());
		
		//then
		assertEquals(2, expenseReports.size());
		ExpenseReportDTO expense1 = expenseReports.get(0);
		assertEquals(1, expense1.getProductId());
		assertEquals("iphone 14 pro", expense1.getProductName());
		assertEquals(15, expense1.getTotalUnit());
		assertEquals(18250d, expense1.getTotalAmount().doubleValue());
	}
}
