
public class Artista implements ElementoMusical {

	private String nombreArtistico;
	private String genero;
	private String nacionalidad;

	public Artista(String nombreArtistico, String genero, String nacionalidad) {
		super();
		this.nombreArtistico = nombreArtistico;
		this.genero = genero;
		this.nacionalidad = nacionalidad;
	}

	@Override
	public String getNombre() {
		return this.nombreArtistico;
	}

	public String getGenero() {
		return genero;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	@Override
	public String toString() {
		return "Artista: " + this.nombreArtistico;
	}

}
