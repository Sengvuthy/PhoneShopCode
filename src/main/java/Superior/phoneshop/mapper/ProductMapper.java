package Superior.phoneshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import Superior.phoneshop.dto.ProductDTO;
import Superior.phoneshop.dto.ProductImportDTO;
import Superior.phoneshop.entity.Product;
import Superior.phoneshop.entity.ProductImportHistory;
import Superior.phoneshop.service.ColorService;
import Superior.phoneshop.service.ModelService;

@Mapper(componentModel = "spring", 
	uses = {ModelService.class, ColorService.class})
public interface ProductMapper {

	@Mapping(target = "model", source = "modelId")
	@Mapping(target = "color", source = "colorId")
	Product toProduct(ProductDTO productDTO);
	
	@Mapping(target = "dateImport", source = "importDTO.importDate")
	@Mapping(target = "pricePerUnit", source = "importDTO.importPrice")
	@Mapping(target = "product", source = "product")
	@Mapping(target = "id", ignore = true)
	ProductImportHistory toProductImportHistory(ProductImportDTO importDTO, Product product);
}
