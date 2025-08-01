package Superior.phoneshop.service;

import Superior.phoneshop.dto.SaleDTO;
import Superior.phoneshop.entity.Sale;

public interface SaleService {
	void sell(SaleDTO saleDTO);
	
	Sale getById(Long saleId);
	void cancelSale(Long saleId);
}
