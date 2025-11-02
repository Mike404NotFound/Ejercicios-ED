
public class Album implements ElementoMusical {

	private String titulo;
	private int anio;
	private String genero;
	private int cantCanciones;

	public Album(String titulo, int anio, String genero, int cantCanciones) {
		this.titulo = titulo;
		this.anio = anio;
		this.genero = genero;
		this.cantCanciones = cantCanciones;
	}

	@Override
	public String getNombre() {
		return this.titulo;
	}

	public int getAnio() {
		return anio;
	}

	public String getGenero() {
		return genero;
	}

	@Override
	public String toString() {
		return "Album: " + this.titulo;
	}

	public int getCantCanciones() {
		return cantCanciones;
	}

}
