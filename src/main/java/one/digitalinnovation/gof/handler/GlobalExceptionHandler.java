package one.digitalinnovation.gof.handler;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import one.digitalinnovation.gof.exception.ValidacaoException;

/**
 * Handler global de exceções para a API REST.
 *
 * <p>Intercepta exceções lançadas pelos controladores e retorna
 * respostas HTTP padronizadas em formato JSON, evitando que stack traces
 * internos vazem para o cliente.</p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Captura exceções de validação de negócio lançadas pela cadeia
	 * de validação ({@link one.digitalinnovation.gof.validation.ClienteValidationChain})
	 * e retorna HTTP 400 Bad Request com corpo JSON padronizado.
	 *
	 * @param ex a exceção de validação
	 * @return resposta HTTP 400 com detalhes do erro
	 */
	@ExceptionHandler(ValidacaoException.class)
	public ResponseEntity<Map<String, Object>> handleValidacaoException(ValidacaoException ex) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", Instant.now().toString());
		body.put("status", HttpStatus.BAD_REQUEST.value());
		body.put("erro", "Erro de Validação de Negócio");
		body.put("mensagem", ex.getMessage());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}
}
