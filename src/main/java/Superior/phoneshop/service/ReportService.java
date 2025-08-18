package Superior.phoneshop.service;

import java.time.LocalDate;
import java.util.List;

import Superior.phoneshop.dto.ReportProductDTO;
import Superior.phoneshop.dto.report.ExpenseReportDTO;
import Superior.phoneshop.projection.ProductSold;

public interface ReportService {

	List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate);
	List<ReportProductDTO> getProductReport(LocalDate startDate, LocalDate endDate);

	List<ExpenseReportDTO> getExpenseReport(LocalDate startDate, LocalDate endDate);
}
