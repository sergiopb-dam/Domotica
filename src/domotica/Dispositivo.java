package domotica;

import java.util.Objects;

/**
 * Clase abstracta que representa un dispositivo genérico con los atributos por defecto que debe
 * tener. Implementa la interfaz Comparable para ordenar los dispositivos según
 * su precio de venta.
 * 
 * @author Sergio
 * @version 1.0
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {

	protected String nombreComercial;
	protected String marca;
	protected double precio;
	protected boolean encendido;

	/**
	 * Valores predeterminados de un nuevo dispositivo genérico. El dispositivo
	 * viene apagado por defecto.
	 * 
	 * @param nombreComercial Nombre del dispositivo.
	 * @param marca           Marca del fabricante del dispositivo.
	 * @param precio          Precio del dispositivo.
	 * @throws IllegalArgumentException Si el nombre comercial y la marca están
	 *                                  vacíos o son nulos y si el precio es menor
	 *                                  que 0.
	 */
	public Dispositivo(String nombreComercial, String marca, double precio) {
		super();
		setNombreComercial(nombreComercial);
		setMarca(marca);
		setPrecio(precio);
		this.encendido = false;
	}

	/**
	 * Enciende el dispositivo.
	 */
	public void encender() {
		if (!encendido)
			this.encendido = true;
	}

	/**
	 * Apaga el dispositivo.
	 */
	public void apagar() {
		if (encendido)
			this.encendido = false;
	}

	/**
	 * Ordena dos dispositivos según su precio.
	 */
	@Override
	public int compareTo(Dispositivo otro) {
		return Double.compare(this.precio, otro.precio);
	}

	/**
	 * Valores a comparar en el equals
	 */
	@Override
	public int hashCode() {
		return Objects.hash(marca, nombreComercial);
	}

	/**
	 * Compara a dos dispositivos, dos dispositivos se consideran iguales si
	 * coinciden en su Nombre Comercial y su marca.
	 */
	@Override
	public boolean equals(Object obj) {
		boolean sonIguales = false;
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Dispositivo other = (Dispositivo) obj;
		if (this.nombreComercial.equals(other.nombreComercial) && this.marca.equals(other.marca))
			sonIguales = true;
		return sonIguales;
	}

	/**
	 * Muestra la información del dispositivo en cuestión.
	 */
	@Override
	public String toString() {
		return "Dispositivo: " + nombreComercial + " | Marca: " + marca + "\nPrecio: " + precio + " | Encendido: "
				+ encendido;
	}

	public String getNombreComercial() {
		return nombreComercial;
	}

	public void setNombreComercial(String nombreComercial) {
		if (nombreComercial == null || nombreComercial.isBlank())
			throw new IllegalArgumentException("Error: el nombre comercial introducido no puede estar vacío");
		this.nombreComercial = nombreComercial;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		if (marca == null || marca.isBlank())
			throw new IllegalArgumentException("Error: la marca introducida no puede estar vacía");
		this.marca = marca;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		if (precio < 0)
			throw new IllegalArgumentException("Error: el precio introducido no puede ser negativo");
		this.precio = precio;
	}

}
