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
		System.out.println("1.Alta profesor\n" + "2.Alta grupo\n" + "3.Baja grupo\n" + "4.Alta excursión\n"
				+ "5.Baja excursión\n" + "6.Modificación excursión\n"
				+ "7.Lista total de excursiones con los nombres y apellidos de los profesores responsables de cada una\n"
				+ "8.Lista total de excursiones finalizadas que se han realizado entre dos fechas dadas\n"
				+ "9.Hacer reseña\n" + "10.Lista de reseñas dado rango de puntuación.\n" + "11.Salir");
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
