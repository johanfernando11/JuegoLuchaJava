public class PersonajeFactory {

    public static Personaje crearJugador(String nombre) {
        return new Jugador(nombre);
    }

    public static Personaje crearEnemigo(String nombre) {
        return new enemigo(nombre);
    }
}