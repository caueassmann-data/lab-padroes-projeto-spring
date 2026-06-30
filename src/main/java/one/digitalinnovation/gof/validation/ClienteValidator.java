package one.digitalinnovation.gof.validation;

import one.digitalinnovation.gof.model.Cliente;

/**
 * Contrato base para a cadeia de validação de {@link Cliente}.
 *
 * <p>Cada implementação desta interface representa um elo na
 * <b>Chain of Responsibility</b>. As implementações devem ser
 * anotadas com {@code @Component} para que o Spring as injete
 * automaticamente no {@link ClienteValidationChain}.</p>
 *
 * @see ClienteValidationChain
 */
public interface ClienteValidator {

	/**
	 * Executa a validação sobre o cliente informado.
	 *
	 * @param cliente o cliente a ser validado
	 * @throws one.digitalinnovation.gof.exception.ValidacaoException
	 *         se a validação falhar
	 */
	void validar(Cliente cliente);
}
