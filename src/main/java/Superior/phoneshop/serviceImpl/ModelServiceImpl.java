package Superior.phoneshop.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import Superior.phoneshop.entity.Model;
import Superior.phoneshop.exception.ResourceNotFoundException;
import Superior.phoneshop.repository.ModelRepository;
import Superior.phoneshop.service.ModelService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ModelServiceImpl implements ModelService{
	
	private ModelRepository modelRepository;
	
	@Override
	public Model save(Model model) {
		return modelRepository.save(model);
	}

	@Override
	public List<Model> getByBrand(Long brandId) {
		return modelRepository.findByBrandId(brandId);
	}

	@Override
	public Model getById(Long id) {
		return modelRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Model", id));
	}
}
