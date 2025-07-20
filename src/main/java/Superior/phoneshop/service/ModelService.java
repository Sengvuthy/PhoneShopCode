package Superior.phoneshop.service;

import java.util.List;

import Superior.phoneshop.entity.Model;

public interface ModelService {
	Model save(Model model);
	
	List<Model> getByBrand(Long brandId);
	Model getById(Long id);
}
