package Superior.phoneshop.serviceImpl;

import org.springframework.stereotype.Service;

import Superior.phoneshop.entity.Color;
import Superior.phoneshop.exception.ResourceNotFoundException;
import Superior.phoneshop.repository.ColorRepository;
import Superior.phoneshop.service.ColorService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ColorServiceImpl implements ColorService{

	private final ColorRepository colorRepository;
	
	@Override
	public Color create(Color color) {
		return null;
	}

	@Override
	public Color getById(Long id) {
		return colorRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Color", id));
	}

}
