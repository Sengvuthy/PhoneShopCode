package Superior.phoneshop.exception;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class API_Exception extends RuntimeException {

	private final HttpStatus status;
	private final String message;
}
