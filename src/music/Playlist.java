package music;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Playlist {
	private String nome;
	public List<Musica> musicas = new ArrayList<>();
	public Map<Genero, Integer> agruparGenero;
	
	public Playlist(String nome) {
		super();
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}
	
	public Integer quantidade(List<Musica> musicas) {
		return  musicas.size();
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Musica> getMusicas() {
		return musicas;
	}
	
	public int quantidade(){
		System.out.println("A Playlist contém: " + musicas.size() + " músicas");
		return musicas.size();
	}

	public Float getDuracaoTotal() {
		Float total = 0f;
		for(Musica music : musicas) {
		total += music.getDuracaoSegundos();
		}
		System.out.println("Duração total da playlist: " + total);
		return total;
	}
	
	public void adicionar(Musica musica) {
		System.out.println("Música " + musica.getTitulo() + " adicionada a playlist: " + this.nome);
		musicas.add(musica);
	}
	
	public int getDuracaoPorGenero(Genero generoBusca) {
	    int total = 0;
	
	    for (Musica m : musicas) {
	        if (m.getGenero() == generoBusca) {
	            total += m.getDuracaoSegundos(); 
	        }
	    }
	    
	    return total;
	}

	
}
