package domotica;

/**
 * Representa una luz inteligente dentro del catálogo. Hereda de Dispositivo e
 * implementa la capacidad de regular su nivel de brillo.
 * 
 * @author Sergio
 * @version 1.0
 */

public class Luz extends Dispositivo implements Regulable {

	/** Brillo máximo permitido para cualquier luz. */
	private static final int BRILLO_MAXIMO = 100;

	/** Brillo mínimo permitido para cualquier luz. */
	private static final int BRILLO_MINIMO = 0;

	/** Cantidad alterada de brillo con cada acción. */
	private static final int INCREMENTO_BRILLO = 10;

	/** Brillo predeterminado al crear una luz. */
	private static final int BRILLO_DEFECTO = 50;

	private String color;
	private int nivelBrillo;

	/**
	 * Construye una nueva luz inteligente. Su brillo viene establecido al valor por
	 * defecto.
	 * 
	 * @param nombreComercial Nombre de la luz.
	 * @param marca           Marca del fabricante.
	 * @param precio          Precio de venta.
	 * @param color           Color de la luz.
	 * @throws IllegalArgumentException Si el color es nulo o está vacío.
	 */
	public Luz(String nombreComercial, String marca, double precio, String color) {
		super(nombreComercial, marca, precio);
		setColor(color);
		this.nivelBrillo = BRILLO_DEFECTO;
	}

	/**
	 * Incrementa el nivel de brillo de la luz en el valor preestablecido. Controla
	 * que el rango sea el establecido.
	 * 
	 * @throws DispositivoApagadoException Si el dispositivo está apagado.
	 */
	@Override
	public void subir() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (nivelBrillo + INCREMENTO_BRILLO <= BRILLO_MAXIMO) {
			nivelBrillo += INCREMENTO_BRILLO;
		} else {
			nivelBrillo = BRILLO_MAXIMO;
		}
	}

	/**
	 * Decrementa el nivel de brillo de la luz en el valor preestablecido. Controla
	 * que el rango sea el establecido.
	 * 
	 * @throws DispositivoApagadoException Si el dispositivo está apagado.
	 */
	@Override
	public void bajar() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (nivelBrillo - INCREMENTO_BRILLO >= BRILLO_MINIMO) {
			nivelBrillo -= INCREMENTO_BRILLO;
		} else {
			nivelBrillo = BRILLO_MINIMO;
		}
	}

	/**
	 * Muestra la información de la Luz inteligente en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\n Color: " + color + " | Nivel de Brillo: " + nivelBrillo + "%";
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		if (color == null || color.isBlank())
			throw new IllegalArgumentException("Error: El color no puede estar vacío.");
		this.color = color;
	}

}
