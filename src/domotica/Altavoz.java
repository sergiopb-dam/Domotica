package domotica;

/**
 * Representa un altavoz inteligente dentro del catálogo. Hereda de Dispositivo
 * e implementa la capacidad de regular su volumen.
 * 
 * @author Sergio
 * @version 1.0
 */

public class Altavoz extends Dispositivo implements Regulable {
	/** Volumen máximo permitido para cualquier altavoz. */
	private static final int VOLUMEN_MAXIMO = 100;

	/** Volumen mínimo permitido para cualquier altavoz. */
	private static final int VOLUMEN_MINIMO = 0;

	/** Cantidad alterada del volumen con cada acción. */
	private static final int INCREMENTO_VOLUMEN = 5;

	/** Volumen predeterminado al crear un altavoz. */
	private static final int VOLUMEN_DEFECTO = 30;

	private String nombreAsistente;
	private int nivelVolumen = 30;

	/**
	 * Construye un nuevo Altavoz inteligente. El dispositivo se inicializa apagado
	 * y con su volumen por defecto.
	 * 
	 * @param nombreComercial El nombre del producto para la venta.
	 * @param marca           La marca fabricante del altavoz.
	 * @param precio          Precio de venta.
	 * @param nombreAsistente Nombre de la IA integrada.
	 * @throws IllegalArgumentException Si nombreAsistente está vacío o es nulo.
	 */
	public Altavoz(String nombreComercial, String marca, double precio, String nombreAsistente) {
		super(nombreComercial, marca, precio);
		setNombreAsistente(nombreAsistente);
		this.nivelVolumen = VOLUMEN_DEFECTO;
	}

	/**
	 * Incrementa el volumen del altavoz en el valor de incremento establecido
	 * controlando que esté dentro del rango.
	 * @throws DispositivoApagadoException
	 */
	@Override
	public void subir() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (nivelVolumen + INCREMENTO_VOLUMEN <= VOLUMEN_MAXIMO) {
			nivelVolumen += INCREMENTO_VOLUMEN;
		} else {
			nivelVolumen = VOLUMEN_MAXIMO;
		}
	}

	/**
	 * Decrementa el volumen del altavoz en el valor de incremento establecido
	 * controlando que esté dentro del rango.
	 * @throws DispositivoApagadoException
	 */
	@Override
	public void bajar() throws DispositivoApagadoException {
		if (!encendido)
			throw new DispositivoApagadoException();
		if (nivelVolumen - INCREMENTO_VOLUMEN >= VOLUMEN_MINIMO) {
			nivelVolumen -= INCREMENTO_VOLUMEN;
		} else {
			nivelVolumen = VOLUMEN_MINIMO;
		}
	}

	/**
	 * Muestra la información del altavoz en cuestión.
	 */
	@Override
	public String toString() {
		return super.toString() + "\nNombre del Asistente: " + nombreAsistente + " | Volumen: " + nivelVolumen + "%";
	}

	public String getNombreAsistente() {
		return nombreAsistente;
	}

	public void setNombreAsistente(String nombreAsistente) {
		if (nombreAsistente == null || nombreAsistente.isBlank())
			throw new IllegalArgumentException("Error: el nombre del asistente no puede estar vacío");
		this.nombreAsistente = nombreAsistente;
	}

	public int getNivelVolumen() {
		return nivelVolumen;
	}


}
