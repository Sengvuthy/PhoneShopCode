package Superior.phoneshop.service;

import Superior.phoneshop.entity.Brand;

public interface BrandService {

	Brand create(Brand brand);

	Brand getById(Integer id);

	Brand update(Integer id, Brand brandUpdate);
}
