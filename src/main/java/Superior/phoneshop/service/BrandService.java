package Superior.phoneshop.service;

import java.util.List;
import java.util.Map;

import Superior.phoneshop.entity.Brand;

public interface BrandService {

	Brand create(Brand brand);
	Brand getById(Integer id);
	Brand update(Integer id, Brand brandUpdate);
	//List<Brand> getBrands();
	List<Brand> getBrands(Map<String, String> param);
}
