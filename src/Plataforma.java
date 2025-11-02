import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import cu.edu.cujae.ceis.tree.binary.BinaryTreeNode;
import cu.edu.cujae.ceis.tree.general.GeneralTree;
import cu.edu.cujae.ceis.tree.iterators.general.InDepthIterator;

public class Plataforma implements ElementoMusical {

	private Plataforma instancia = null;
	private String nombre;
	private int anioDeCreacion;
	private GeneralTree<ElementoMusical> plataforma;

	private Plataforma(String nombre, int anioDeCreacion) {
		this.nombre = nombre;
		this.anioDeCreacion = anioDeCreacion;
		this.plataforma = new GeneralTree<>();
		BinaryTreeNode<ElementoMusical> raiz = new BinaryTreeNode<>(this);
		plataforma.setRoot(raiz);
	}

	public Plataforma getInstacia(String nombre, int anioDeCreacion) {
		if (instancia == null) {
			instancia = new Plataforma(nombre, anioDeCreacion);
		} else {
			System.out.println("Ya existe la plataforma");
		}

		return instancia;
	}

	@Override
	public String getNombre() {
		return this.nombre;
	}

	@Override
	public String toString() {
		return "Plataforma: " + nombre;
	}

	public int getAnio() {
		return this.anioDeCreacion;
	}

	// iniciso b) Cancion mas reproducida

	public Cancion cancionMasReproducida() {

		InDepthIterator<ElementoMusical> it = plataforma.inDepthIterator();
		Cancion max = null;
		int maxRep = -1;

		while (it.hasNext()) {
			ElementoMusical elem = it.next();
			if (elem instanceof Cancion) {
				Cancion c = (Cancion) elem;
				if (c.getReproducciones() > maxRep) {
					maxRep = c.getReproducciones();
					max = c;
				}
			}

		}
		return max;
	}

	// iniciso C) Transferir entre Sellos

	public void transferirArtista(String nombre, String nuevoSello) {
		boolean comprobar = false;
		InDepthIterator<ElementoMusical> it = plataforma.inDepthIterator();
		BinaryTreeNode<ElementoMusical> artistaNode = null;
		BinaryTreeNode<ElementoMusical> nuevoSellloNode = null;

		while (it.hasNext() && !comprobar) {
			BinaryTreeNode<ElementoMusical> nodoActual = it.nextNode();
			ElementoMusical elem = (ElementoMusical) nodoActual.getInfo();

			if (elem instanceof Artista && elem.getNombre().equals(nombre)) {
				artistaNode = nodoActual;
			}

			if (elem instanceof Sello && elem.getNombre().equals(nuevoSello)) {
				nuevoSellloNode = nodoActual;
			}

			if (artistaNode != null && nuevoSellloNode != null) {
				comprobar = true;
			}

		}

		if (comprobar) {
			plataforma.deleteNode(artistaNode);
			plataforma.insertNode(artistaNode, nuevoSellloNode);
		}

	}

	// inciso d) Agregar Canciones a un Album

	public void agregarCancionesAAlbum(String nombreArtista, String tituloAlbum, List<Cancion> nuevasCanciones) {

		BinaryTreeNode<ElementoMusical> albumNode = null;
		boolean encontrado = false;

		InDepthIterator<ElementoMusical> it = plataforma.inDepthIterator();
		while (it.hasNext() && !encontrado) {
			BinaryTreeNode<ElementoMusical> node = it.nextNode();
			ElementoMusical info = node.getInfo();

			if (info instanceof Artista) {
				if (info.getNombre().equals(nombreArtista)) {
					for (BinaryTreeNode<ElementoMusical> hijo : plataforma.getSons(node)) {
						if (!encontrado) {
							ElementoMusical datos = hijo.getInfo();
							if (datos instanceof Album) {
								if (datos.getNombre().equals(tituloAlbum)) {
									albumNode = hijo;
									encontrado = true;
								}
							}

						}
					}
				}
			}

		}

		if (albumNode != null) {
			for (Cancion c : nuevasCanciones) {
				plataforma.insertNode(new BinaryTreeNode<>(c), albumNode);
			}

		}

	}

	// inciso e) Generar PlayList

	public Queue<ElementoMusical> generarPlayList(Map<String, Integer> artistasCantidad) {

		Queue<ElementoMusical> playList = new ArrayDeque<>();
		InDepthIterator<ElementoMusical> it = plataforma.inDepthIterator();

		while (it.hasNext()) {
			BinaryTreeNode<ElementoMusical> elem = it.nextNode();
			if (elem.getInfo() instanceof Artista) {
				Artista a = (Artista) elem.getInfo();
				String nombre = a.getNombre();
				if (artistasCantidad.containsKey(nombre)) {
					int cantidad = artistasCantidad.get(nombre);
					int agregadas = 0;
					for (BinaryTreeNode<ElementoMusical> albumNode : plataforma.getSons(elem)) {
						for (BinaryTreeNode<ElementoMusical> cancionNode : plataforma.getSons(albumNode)) {
							if (cancionNode.getInfo() instanceof Cancion && agregadas < cantidad) {
								Cancion c = (Cancion) cancionNode.getInfo();
								playList.offer(c);
								agregadas++;
							}
						}

					}
				}
			}
		}

		return playList;
	}

}
