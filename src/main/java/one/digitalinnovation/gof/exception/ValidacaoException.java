package one.digitalinnovation.gof.exception;

/**
 * Exceção customizada lançada pelos elos da cadeia de validação
 * ({@code ClienteValidator}) quando uma regra de negócio é violada.
 *
 * <p>Estende {@link RuntimeException} para evitar a necessidade de
 * declaração explícita nos métodos que a utilizam.</p>
 */
public class ValidacaoException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ValidacaoException(String mensagem) {
		super(mensagem);
	}
}
