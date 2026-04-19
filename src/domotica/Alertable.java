package domotica;

/**
 * Interfaz que define las operaciones de alerta para dispositivos de seguridad.
 * Cualquier dispositivo que implemente esta interfaz debe ser capaz de
 * gestionar estados y mensajes de aviso.
 * 
 * @author Sergio
 * @version 1.0
 */
public interface Alertable {
	/**
	 * Activa una alerta en el dispositivo con un mensaje específico. *
	 * 
	 * @param mensaje Texto descriptivo de la causa de la alerta.
	 * 
	 * @throws DispositivoApagadoException Si el dispositivo no está encendido.
	 */
	public void activarAlerta(String mensaje) throws DispositivoApagadoException;

	/**
	 * Desactiva cualquier alerta activa en el dispositivo.
	 * 
	 * @throws DispositivoApagadoException Si el dispositivo está apagado.
	 */
	public void desactivarAlerta() throws DispositivoApagadoException;

	/**
	 * Indica si el dispositivo tiene actualmente una alerta activa.
	 * 
	 * @return true si la alerta está activada, false en caso contrario.
	 */
	public boolean alertaActiva();
}
