package domotica;

/**
 * Representa a un Termostato dentro del catálogo. Hereda de Dispositivo e
 * implementa la capacidad de alertar con un mensaje personalizado y suprimir la
 * alerta.
 * 
 * @author Sergio
 * @version 1.0
 */
public class Termostato extends Dispositivo implements Alertable {

	/** Valor mínimo de la temperatura objetivo del termostato. */
	private static final int TEMPERATURA_MINIMA = 15;

	/** Valor máximo de la temperatura objetivo del termostato. */
	private static final int TEMPERATURA_MAXIMA = 40;

	private double temperaturaObjetivo;
	private ModoFuncionamiento modoFuncionamiento;
	private boolean alertaActiva;
	private String mensajeAlerta = "";

	/**
	 * Construye un nuevo termostato. Por defecto su modo de funcionamiento sera
	 * COLD.
	 * 
	 * @param nombreComercial
	 * @param marca
	 * @param precio
	 * @param temperaturaObjetivo
	 * @param modoFuncionamiento
	 * @throws IllegalArgumentException Si el nombre comercial y la marca son nulos
	 *                                  o están vacíos y la temperatura objetivo
	 *                                  esté fuera del rango establecido.
	 */
	public Termostato(String nombreComercial, String marca, double precio, double temperaturaObjetivo,
			ModoFuncionamiento modoFuncionamiento) {
		super(nombreComercial, marca, precio);
		setTemperaturaObjetivo(temperaturaObjetivo);
		this.modoFuncionamiento = ModoFuncionamiento.COLD;
	}

	/**
	 * Alterna el modo de funcionamiento del termostato entre los valores
	 * enumerados.
	 */
	public void cambiarModo() {
		if (this.modoFuncionamiento == ModoFuncionamiento.COLD) {
			this.modoFuncionamiento = ModoFuncionamiento.HEAT;
		} else {
			this.modoFuncionamiento = ModoFuncionamiento.COLD;
		}
	}

	/**
	 * Activa una alerta con su correspondiente mensaje.
	 * 
	 * @throws DispositivoApagadoException Si el termostato está apagado.
	 */
	@Override
	public void activarAlerta(String mensaje) throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (!alertaActiva()) {
			this.mensajeAlerta = mensaje;
			alertaActiva = true;
		}
	}

	/**
	 * Desactiva una alerta.
	 * 
	 * @throws DispositivoApagadoException Si el termostato está apagado.
	 */
	@Override
	public void desactivarAlerta() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (alertaActiva()) {
			this.mensajeAlerta = "";
			alertaActiva = false;
		}

	}

	/**
	 * Muestra si hay una alerta activa actualmente.
	 */
	@Override
	public boolean alertaActiva() {
		return this.alertaActiva;
	}

	/**
	 * Muestra la información del termostato en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\nTemperatura objetivo: " + temperaturaObjetivo + "Cº | Modo de Funcionamiento: "
				+ modoFuncionamiento + "\nAlerta Activa: " + alertaActiva + " | Mensaje de Alerta: " + mensajeAlerta;
	}

	public double getTemperaturaObjetivo() {
		return temperaturaObjetivo;
	}

	public void setTemperaturaObjetivo(double temperaturaObjetivo) {
		if (temperaturaObjetivo < TEMPERATURA_MINIMA || temperaturaObjetivo > TEMPERATURA_MAXIMA)
			throw new IllegalArgumentException("Error: La temperatura objetivo debe estar entre los 15 cº y los 40cº");
		this.temperaturaObjetivo = temperaturaObjetivo;
	}

	public ModoFuncionamiento getModoFuncionamiento() {
		return modoFuncionamiento;
	}

	public String getMensajeAlerta() {
		return mensajeAlerta;
	}

}
