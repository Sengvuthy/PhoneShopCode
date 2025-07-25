package Superior.phoneshop.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class SaleDTO {

	@NotEmpty
	private List<ProductSaleDTO> products;
	private LocalDate saleDate;
}
