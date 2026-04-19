package domotica;

/**
 * Interfaz que define las operaciones de subir y bajar valores para los
 * dispositivos inteligentes que la requieran. Cualquier dispositivo que la
 * implemente debe ser capaz de subir y bajar los parámetros que necesite
 * gestionar.
 * 
 * @author Sergio
 * @version 1.0
 */
public interface Regulable {

	/**
	 * Incrementa el valor de cualquier variable según los parámetros establecidos.
	 * 
	 * @throws DispositivoApagadoException Si el dispositivo no está encendido.
	 */
	public void subir() throws DispositivoApagadoException;

	/**
	 * Decrementa el valor de cualquier variable según los parámetros establecidos.
	 * 
	 * @throws DispositivoApagadoException Si el dispositivo no está encendido.
	 */
	public void bajar() throws DispositivoApagadoException;
}
