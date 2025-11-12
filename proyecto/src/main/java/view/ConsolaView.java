package view;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

import model.Excursion;
import model.Grupo;
import model.Profesor;
import model.ProfesorAcomp;
import model.Resenya;

public class ConsolaView {
	private final Scanner sc = new Scanner(System.in);

	/**
	 * Muestra el menú principal y devuelve la opción seleccionada por el usuario.
	 */
	public int menu() {
		System.out.println("1.Alta professor\n" + "2.Alta grup\n" + "3.Baixa grup\n" + "4.Alta excursió\n"
				+ "5.Baixa excursió\n" + "6.Modificació excursió\n"
				+ "7.Llistat total d’excursions amb els noms i cognoms dels professors responsables de cadascuna.\n"
				+ "8.Llistat d’excursions finalitzades que s’han realitzat entre dues dates donades\n."
				+ "9.Fer ressenya\n" + "10.Llistat de ressenyes donat rang de puntuació.\n" + "11. Eixir");
		return leerEntero();
	}

	/**
	 * Pide un texto al usuario (por ejemplo, título o autor).
	 */
	public String pedir(String etiqueta) {
		System.out.print(etiqueta + ": ");
		return sc.nextLine().trim();
	}

	/**
	 * Pide un número entero al usuario, VALIDANDO que lo introduzca correctamente.
	 */
	public int pedirEntero(String etiqueta) {
		System.out.print(etiqueta + ": ");
		return leerEntero();
	}

	// Pide una fecha al usuario en formato (yyyy-mm-dd)
	public Date pedirFecha(String etiqueta) {
		System.out.println(etiqueta + ": ");
		return leerFecha();
	}

	/**
	 * Saca un listado de todos los grupos.
	 */
	public void mostrarListaGrupos(List<Grupo> grupos) {
		System.out.println("=== LISTADO DE GRUPOS ===");
		if (grupos.isEmpty()) {
			System.out.println("(sin registros)");
		} else {
			grupos.forEach(System.out::println);
		}
	}

	/**
	 * Saca un listado de todos las Excursiones
	 */
	public void mostrarListaExcursiones(List<Excursion> excursiones) {
		System.out.println("=== LISTADO DE EXCURSIONES ===");
		if (excursiones.isEmpty()) {
			System.out.println("(sin registros)");
		} else {
			excursiones.forEach(System.out::println);
		}
	}

	/**
	 * Saca un listado de todos los profesores
	 */
	public void mostrarListaProfesores(List<Profesor> profesores) {
		System.out.println("=== LISTADO DE PROFESORES ===");
		if (profesores.isEmpty()) {
			System.out.println("(sin registros)");
		} else {
			profesores.forEach(System.out::println);
		}
	}

	/**
	 * Saca un listado de todos los profesores que acompañan
	 */
	public void mostrarListaProfesoresAcomp(List<ProfesorAcomp> profesoresAcom) {
		System.out.println("=== LISTADO DE PROFESORES QUE ACOMPAÑAN ===");
		if (profesoresAcom.isEmpty()) {
			System.out.println("(sin registros)");
		} else {
			profesoresAcom.forEach(System.out::println);
		}
	}
	/**
	 * Saca un listado de  reseñas
	 */
	public void mostrarListaResenyas(List<Resenya> resenyas) {
		System.out.println("=== LISTADO DE RESEÑAS ===");
		if (resenyas.isEmpty()) {
			System.out.println("(sin registros)");
		} else {
			resenyas.forEach(System.out::println);
		}
	}

	/**
	 * Este metodo lo hacemos para sacar por pantalla los mensajes de información
	 */
	public void info(String msg) {
		System.out.println(msg);
	}

	/**
	 * Este otro metodo es para mostrar los mensajes de errorr.
	 */
	public void error(String msg) {
		System.err.println("ERROR: " + msg);
	}

	/**
	 * Lee un número entero desde teclado y repite mientras no sea válido.
	 */
	private int leerEntero() {
		while (true) {
			String s = sc.nextLine().trim();
			try {
				return Integer.parseInt(s);
			} catch (NumberFormatException e) {
				System.out.print("Introduce un número entero válido: ");
			}
		}
	}

	private Date leerFecha() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setLenient(false); // Para validación estricta

		while (true) {
			String s = sc.nextLine().trim();
			try {
				java.util.Date utilDate = sdf.parse(s);
                return new java.sql.Date(utilDate.getTime());
			} catch (ParseException e) {
				System.out.print("Formato inválido. Introduce una fecha (dd/MM/yyyy): ");
			}
		}
	}
}
