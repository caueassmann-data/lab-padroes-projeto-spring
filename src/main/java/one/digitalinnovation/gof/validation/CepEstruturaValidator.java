package one.digitalinnovation.gof.validation;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import one.digitalinnovation.gof.exception.ValidacaoException;
import one.digitalinnovation.gof.model.Cliente;

/**
 * Elo da cadeia de validação que verifica o formato do CEP do cliente
 * antes de consumir a API externa ViaCEP via OpenFeign.
 *
 * <p>Valida se o CEP informado contém exatamente 8 dígitos numéricos.
 * Essa verificação antecipada evita chamadas desnecessárias ao serviço
 * externo com dados sabidamente inválidos.</p>
 */
@Order(4)
@Component
public class CepEstruturaValidator implements ClienteValidator {

	private static final String CEP_PATTERN = "\\d{8}";

	@Override
	public void validar(Cliente cliente) {
		if (cliente.getEndereco() == null || cliente.getEndereco().getCep() == null
				|| cliente.getEndereco().getCep().trim().isEmpty()) {
			throw new ValidacaoException("O endereço com CEP é obrigatório.");
		}

		String cep = cliente.getEndereco().getCep();
		if (!cep.matches(CEP_PATTERN)) {
			throw new ValidacaoException(
					"O CEP informado é inválido. Deve conter exatamente 8 dígitos numéricos. Recebido: " + cep);
		}
	}
}
