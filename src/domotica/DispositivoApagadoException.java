package domotica;

/**
 * Hereda de Exception y muestra la información del error si el dispositivo se
 * encuentra apagado.
 * 
 * @author Sergio
 * @version 1.0
 */
public class DispositivoApagadoException extends Exception {

	private static final long serialVersionUID = 1L;

	public DispositivoApagadoException() {
		super("Error: el dispositivo está apagado.");
	}
}
