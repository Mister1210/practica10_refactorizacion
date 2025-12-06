package practica;

import java.util.Random;
import java.util.Scanner;

public class Juego {

	private static final int TAMANO_TABLERO = 5;
	private static final int NUM_TESOROS = 5;
	private static final int MAX_INTENTOS = 10;

	private static final Random R = new Random();
	private static final Scanner teclado = new Scanner(System.in);

	private static Casilla[][] tablero = new Casilla[TAMANO_TABLERO][TAMANO_TABLERO];
	private static int tesorosEncontrados = 0;

	public static void main(String[] args) {
		imprimir("Iniciando juego...");
		limpiarTablero();
		ponerTesoros();
		jugar();

		teclado.close();
	}

	private static void imprimir(String mensaje) {
		System.out.println(mensaje);
	}

	private static void imprimirSinSalto(String mensaje) {
		System.out.print(mensaje);
	}

	private static void limpiarTablero() {
		for (int i = 0; i < TAMANO_TABLERO; i++) {
			for (int j = 0; j < TAMANO_TABLERO; j++) {
				tablero[i][j] = new Casilla();
			}
		}
	}

	private static void ponerTesoros() {
		int colocados = 0;
		while (colocados < NUM_TESOROS) {
			int f = R.nextInt(TAMANO_TABLERO);
			int c = R.nextInt(TAMANO_TABLERO);

			if (!tablero[f][c].hasTesoro()) {
				tablero[f][c].setTesoro(true);
				colocados++;
			}
		}
	}

	private static void jugar() {
		int intentos = 0;

		while (intentos < MAX_INTENTOS) {
			int f = leerCoordenada("fila");
			int c = leerCoordenada("columna");

			if (esCoordenadaValida(f, c)) {
				verificarCasilla(f, c);
				intentos++;
			} else {
				imprimir("Coordenadas fuera del tablero.");
			}

			imprimirTablero();

			if (tesorosEncontrados == NUM_TESOROS) {
				imprimir("¡Has ganado!");
				return;
			}
		}
		imprimir("Has perdido. Fin del juego.");
	}

	private static int leerCoordenada(String tipo) {
		imprimir("Introduce " + tipo + " (0-" + (TAMANO_TABLERO - 1) + "):");
		while (!teclado.hasNextInt()) {
			imprimir("Por favor, introduce un número válido.");
			teclado.next();
			imprimir("Introduce " + tipo + ":");
		}
		return teclado.nextInt();
	}

	private static boolean esCoordenadaValida(int f, int c) {
		return f >= 0 && f < TAMANO_TABLERO && c >= 0 && c < TAMANO_TABLERO;
	}

	private static void verificarCasilla(int f, int c) {
		Casilla casillaActual = tablero[f][c];

		if (casillaActual.hasTesoro()) {
			if (!casillaActual.isVisitada()) {
				imprimir("¡Tesoro encontrado!");
				tesorosEncontrados++;
			} else {
				imprimir("Ya habías encontrado este tesoro.");
			}
		} else {
			imprimir("Nada aquí...");
		}
		casillaActual.setVisitada(true);
	}

	private static void imprimirTablero() {
		for (int i = 0; i < TAMANO_TABLERO; i++) {
			for (int j = 0; j < TAMANO_TABLERO; j++) {
				Casilla cas = tablero[i][j];
				if (cas.isVisitada()) {
					if (cas.hasTesoro()) {
						imprimirSinSalto(" 0 ");
					} else {
						imprimirSinSalto(" X ");
					}
				} else {
					imprimirSinSalto(" - ");
				}
			}
			imprimir("");
		}
	}
}