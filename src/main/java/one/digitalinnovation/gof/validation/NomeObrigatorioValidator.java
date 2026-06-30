package one.digitalinnovation.gof.validation;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import one.digitalinnovation.gof.exception.ValidacaoException;
import one.digitalinnovation.gof.model.Cliente;

/**
 * Elo da cadeia de validação que verifica se o nome do cliente
 * foi preenchido corretamente.
 *
 * <p>Executa primeiro na corrente ({@code @Order(1)}) pois é a
 * validação mais básica e barata de ser realizada.</p>
 */
@Order(1)
@Component
public class NomeObrigatorioValidator implements ClienteValidator {

	@Override
	public void validar(Cliente cliente) {
		if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
			throw new ValidacaoException("O nome do cliente é obrigatório e não pode estar vazio.");
		}
	}
}
