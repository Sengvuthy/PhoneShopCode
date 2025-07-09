package Superior.phoneshop.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends API_Exception {

	public ResourceNotFoundException(String resourceName, Integer id) {
		super(HttpStatus.NOT_FOUND, String.format("%s With id = %d is not founded", resourceName, id));
	}
}
