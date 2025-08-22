package Superior.phoneshop.controler;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Superior.phoneshop.dto.ModelDTO;
import Superior.phoneshop.entity.Model;
import Superior.phoneshop.service.ModelService;
import Superior.phoneshop.service.util.ModelMapper;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@PreAuthorize("hasAuthority('model:write")
@RequestMapping("/models")
public class ModelController {

	private final ModelService modelService;
	private final ModelMapper modelMapper;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> create(@RequestBody ModelDTO modelDTO) {
	    Model model = modelMapper.toModel(modelDTO);
	    model = modelService.save(model);
	    return ResponseEntity.ok(model);
	}
}
