
public class Cancion implements ElementoMusical {

	private String titulo;
	private String duracion;
	private int numPista;
	private int reproducciones;

	public Cancion(String titulo, String duracion, int numPista, int reproducciones) {
		this.titulo = titulo;
		this.duracion = duracion;
		this.numPista = numPista;
		this.reproducciones = reproducciones;
	}

	@Override
	public String getNombre() {
		return this.titulo;
	}

	public String getDuracion() {
		return duracion;
	}

	public int getPista() {
		return numPista;
	}

	public int getReproducciones() {
		return reproducciones;
	}

	@Override
	public String toString() {
		return "Cancion: " + this.titulo + " (y tiene un total de: " + reproducciones + "reproducciones)";
	}

}
