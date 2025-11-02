
public class Sello implements ElementoMusical {

	private String nombre;
	private String pais;
	private int anioFundacion;

	public Sello(String nombre, String pais, int anioFundacion) {
		this.nombre = nombre;
		this.pais = pais;
		this.anioFundacion = anioFundacion;
	}

	@Override
	public String getNombre() {
		return this.nombre;
	}

	public String getPais() {
		return pais;
	}

	public int getAnioFundacion() {
		return anioFundacion;
	}

	@Override
	public String toString() {
		return "Sello: " + nombre;
	}

}
