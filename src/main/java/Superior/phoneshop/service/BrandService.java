package Superior.phoneshop.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import Superior.phoneshop.entity.Brand;

public interface BrandService {

	Brand create(Brand brand);
	Brand getById(Long id);
	Brand update(Long id, Brand brandUpdate);
	//List<Brand> getBrands();
	Page<Brand> getBrands(Map<String, String> param);
}
