import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del jugador: ");
        String nombreJugador = scanner.nextLine();

        System.out.print("Ingrese el nombre del enemigo: ");
        String nombreEnemigo = scanner.nextLine();

        Personaje jugador =
                PersonajeFactory.crearJugador(nombreJugador);

        Personaje enemigo =
                PersonajeFactory.crearEnemigo(nombreEnemigo);

        JuegoLucha juego =
                new JuegoLucha(jugador, enemigo);

        juego.iniciarPelea();
    }
}