package Superior.phoneshop.service;

import Superior.phoneshop.entity.Color;

public interface ColorService {

	Color create(Color color);
	Color getById(Long id);
}
