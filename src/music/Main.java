package music;

public class Main {

	public static void main(String[] args) {
		Playlist playlist = new Playlist("Para trabalhar");

		playlist.adicionar(new Musica("Construção", "Chico Buarque", Genero.MPB, 380));
		playlist.adicionar(new Musica("Panis et Circenses", "Os Mutantes", Genero.MPB, 195));
		playlist.adicionar(new Musica("Blue in Green", "Miles Davis", Genero.JAZZ, 337));
		playlist.getDuracaoTotal();
		playlist.getMusicas();	
		playlist.quantidade();
		
	}

}