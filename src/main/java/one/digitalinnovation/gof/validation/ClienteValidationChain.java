package one.digitalinnovation.gof.validation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import one.digitalinnovation.gof.model.Cliente;

/**
 * Gerenciador da corrente de validação (<b>Chain of Responsibility</b>).
 *
 * <p>Injeta dinamicamente todos os beans que implementam {@link ClienteValidator}
 * e os executa sequencialmente. A ordem de execução é determinada pela anotação
 * {@code @Order} presente em cada implementação.</p>
 *
 * <p>Se qualquer validador lançar uma exceção, a execução é interrompida
 * imediatamente, impedindo que dados inválidos cheguem ao banco de dados
 * ou à API externa.</p>
 *
 * @see ClienteValidator
 */
@Component
public class ClienteValidationChain {

	@Autowired
	private List<ClienteValidator> validadores;

	/**
	 * Executa todos os validadores da corrente sobre o cliente informado.
	 *
	 * @param cliente o cliente a ser validado
	 * @throws one.digitalinnovation.gof.exception.ValidacaoException
	 *         se qualquer validação falhar
	 */
	public void executar(Cliente cliente) {
		for (ClienteValidator validador : validadores) {
			validador.validar(cliente);
		}
	}
}
