package Superior.phoneshop.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ReportProductDTO {

	private Long ProductId;
	private String productName;
	private Integer unit;
	private BigDecimal totalAmount;
}
