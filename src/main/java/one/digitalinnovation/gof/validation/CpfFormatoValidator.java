package one.digitalinnovation.gof.validation;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import one.digitalinnovation.gof.exception.ValidacaoException;
import one.digitalinnovation.gof.model.Cliente;

/**
 * Elo da cadeia de validação que verifica o formato do CPF do cliente.
 *
 * <p>Valida se o CPF informado contém exatamente 11 dígitos numéricos.
 * Não realiza validação matemática dos dígitos verificadores.</p>
 */
@Order(2)
@Component
public class CpfFormatoValidator implements ClienteValidator {

	private static final String CPF_PATTERN = "\\d{11}";

	@Override
	public void validar(Cliente cliente) {
		if (cliente.getCpf() == null || cliente.getCpf().trim().isEmpty()) {
			throw new ValidacaoException("O CPF do cliente é obrigatório.");
		}
		if (!cliente.getCpf().matches(CPF_PATTERN)) {
			throw new ValidacaoException(
					"O CPF informado é inválido. Deve conter exatamente 11 dígitos numéricos.");
		}
	}
}
