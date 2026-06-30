package one.digitalinnovation.gof.validation;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import one.digitalinnovation.gof.exception.ValidacaoException;
import one.digitalinnovation.gof.model.Cliente;
import one.digitalinnovation.gof.model.ClienteRepository;

/**
 * Elo da cadeia de validação que impede a duplicidade de CPF no banco de dados.
 *
 * <p>Consulta o {@link ClienteRepository} para verificar se já existe outro
 * cliente cadastrado com o mesmo CPF. Na atualização, permite que o próprio
 * cliente mantenha seu CPF (compara IDs).</p>
 */
@Order(3)
@Component
public class CpfDuplicadoValidator implements ClienteValidator {

	@Autowired
	private ClienteRepository clienteRepository;

	@Override
	public void validar(Cliente cliente) {
		Optional<Cliente> existente = clienteRepository.findByCpf(cliente.getCpf());

		if (existente.isPresent()) {
			// Permite atualização: se o ID do existente for o mesmo do cliente sendo validado, não é duplicata
			boolean mesmoCliente = cliente.getId() != null
					&& cliente.getId().equals(existente.get().getId());
			if (!mesmoCliente) {
				throw new ValidacaoException(
						"Já existe um cliente cadastrado com o CPF informado: " + cliente.getCpf());
			}
		}
	}
}
