package principal;

import domotica.Altavoz;
import domotica.Camara;
import domotica.Dispositivo;
import domotica.DispositivoApagadoException;
import domotica.Luz;
import domotica.ModoFuncionamiento;
import domotica.Termostato;
import java.util.Arrays;

/**
 * Prueba el funcionamiento de los distintos dispositivos dentro del catálogo y
 * captura los posibles errores que puedan aparecer.
 * 
 * @author Sergio
 * @version 1.0
 */
public class Main {

	public static void main(String[] args) {

		Altavoz altavoz = new Altavoz("Super 67", "JBL", 50.53, "Siri");
		Luz luz = new Luz("Alight", "AliExpress", 20.99, "Roja");
		Termostato termostato = new Termostato("Super Fresh", "Almison", 258.99, 35, ModoFuncionamiento.HEAT);
		Camara camara = new Camara("Pomelo", "GoPro", 78.99, "1920x1080");

		Dispositivo[] dispositivos = { altavoz, luz, termostato, camara };

		Arrays.sort(dispositivos);
		for (Dispositivo d : dispositivos) {
			System.out.println(d);
			System.out.println("------------------------------------------");
		}

		for (Dispositivo d : dispositivos) {
			try {
				d.encender();
				if (d instanceof Altavoz) {
					((Altavoz) d).subir();
					((Altavoz) d).subir();
					System.out.println(((Altavoz) d).getNombreAsistente());
				}
				if (d instanceof Luz) {
					((Luz) d).subir();
					((Luz) d).subir();
					((Luz) d).setColor("Azul");
				}
				if (d instanceof Termostato) {
					((Termostato) d).cambiarModo();
					((Termostato) d).activarAlerta("Motor enfriándose");
				}
				if (d instanceof Camara) {
					((Camara) d).iniciarGrabacion();
					((Camara) d).activarAlerta("Grabación iniciada");
				}
			} catch (DispositivoApagadoException e) {
				System.out.println(e.getMessage());
			}
		}

		System.out.println("\n*****************************************************");
		for (Dispositivo d : dispositivos) {
			System.out.println(d);
			System.out.println("------------------------------------------");
		}

		altavoz.apagar();
		try {
			altavoz.subir();
		} catch (DispositivoApagadoException e) {
			System.out.println(e.getMessage());
		}
	}

}
