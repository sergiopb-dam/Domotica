package domotica;

/**
 * Representa una Cámara de seguridad dentro del catálogo. Hereda de dispositivo
 * e implementa la capacidad de alertar con sus respectivos mensajes y
 * desactivar la alerta.
 * 
 * @author Sergio
 * @version 1.0
 */
public class Camara extends Dispositivo implements Alertable {

	private String resolucion;
	private boolean isGrabando;
	private String mensajeAlerta = "";
	private boolean isAlertaActiva;

	/**
	 * Construye una nueva cámara de seguridad.
	 * 
	 * @param nombreComercial Nombre del modelo de la cámara.
	 * @param marca           Marca del fabricante de la cámara.
	 * @param precio          Precio de venta.
	 * @param resolucion      Resolución de la cámara.
	 * @throws IllegalArgumentException Si la resolución está vacía o es nula.
	 */
	public Camara(String nombreComercial, String marca, double precio, String resolucion) {
		super(nombreComercial, marca, precio);
		setResolucion(resolucion);
	}

	/**
	 * Inicia la grabación de la cámara.
	 * 
	 * @throws DispositivoApagadoException Si la cámara está apagada.
	 */
	public void iniciarGrabacion() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (!this.isGrabando)
			this.isGrabando = true;
	}

	/**
	 * Detiene la grabación de la cámara.
	 * 
	 * @throws DispositivoApagadoException Si la cámara está apagada.
	 */
	public void detenerGrabacion() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (this.isGrabando)
			this.isGrabando = false;
	}

	/**
	 * Activa la alerta con el mensaje establecido
	 * 
	 * @throws DispositivoApagadoException Si la cámara está apagada.
	 */
	@Override
	public void activarAlerta(String mensaje) throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (!alertaActiva()) {
			this.mensajeAlerta = mensaje;
			isAlertaActiva = true;
		}
	}

	/**
	 * Desactiva la alerta actual.
	 * 
	 * @throws DispositivoApagadoException Si la cámara está apagada.
	 */
	@Override
	public void desactivarAlerta() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (alertaActiva()) {
			this.mensajeAlerta = "";
			isAlertaActiva = false;
		}
	}

	/** Devuelve estado de la alerta de la cámara. */
	@Override
	public boolean alertaActiva() {
		return isAlertaActiva;
	}

	/** Muestra la información de la cámara en cuestión. */
	@Override
	public String toString() {
		return super.toString() + "\nResolución: " + resolucion + " | Está grabando: " + isGrabando
				+ "\n Mensaje de Alerta: " + mensajeAlerta + " | Alerta Activa: " + isAlertaActiva;
	}

	public String getResolucion() {
		return resolucion;
	}

	public void setResolucion(String resolucion) {
		if (resolucion == null || resolucion.isBlank())
			throw new IllegalArgumentException("Error: La resolución no puede estar vacía");
		this.resolucion = resolucion;
	}

	public void setGrabando(boolean isGrabando) {
		this.isGrabando = isGrabando;
	}

	public String getMensajeAlerta() {
		return mensajeAlerta;
	}

	public boolean isAlertaActiva() {
		return isAlertaActiva;
	}

}
