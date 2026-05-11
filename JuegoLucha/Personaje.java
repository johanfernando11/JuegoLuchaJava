import java.util.Random;

public abstract class Personaje {

    protected String nombre;
    protected int puntosDeVida;
    protected final int MIN_DANO = 10;
    protected final int MAX_DANO = 30;

    public Personaje(String nombre) {
        this.nombre = nombre;
        this.puntosDeVida = 100;
    }

    public void atacar(Personaje oponente) {
        Random random = new Random();

        int dano = random.nextInt((MAX_DANO - MIN_DANO) + 1) + MIN_DANO;

        oponente.recibirDano(dano);

        System.out.println(nombre + " ataca a "
                + oponente.getNombre()
                + " causando "
                + dano
                + " puntos de daño.");
    }

    public void recibirDano(int dano) {
        puntosDeVida -= dano;

        if (puntosDeVida < 0) {
            puntosDeVida = 0;
        }
    }

    public boolean estaVivo() {
        return puntosDeVida > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }
}