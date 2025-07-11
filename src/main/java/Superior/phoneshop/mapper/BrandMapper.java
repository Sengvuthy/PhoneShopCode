package Superior.phoneshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import Superior.phoneshop.dto.BrandDTO;
import Superior.phoneshop.entity.Brand;

@Mapper
public interface BrandMapper {

	BrandMapper INSTANCE = Mappers.getMapper(BrandMapper.class);
	Brand toBrand(BrandDTO dto);
	
	BrandDTO toBrandDTO(Brand entity);
}
