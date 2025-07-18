package Superior.phoneshop.serviceImpl;

import org.springframework.stereotype.Service;

import Superior.phoneshop.entity.Model;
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
}
