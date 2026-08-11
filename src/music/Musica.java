package music;

public class Musica {
private String titulo;
private String artista;
private Genero genero;
private float duracaoSegundos;


public Musica(String titulo, String artista, Genero genero, float duracao) {
this.titulo = titulo;
this.artista = artista;
this.genero = genero;
this.duracaoSegundos = duracao;
}


public String getTitulo() {
	return titulo;
}


public void setTitulo(String titulo) {
	this.titulo = titulo;
}


public String getArtista() {
	return artista;
}


public void setArtista(String artista) {
	this.artista = artista;
}


public Genero getGenero() {
	return genero;
}


public void setGenero(Genero genero) {
	this.genero = genero;
}


public float getDuracaoSegundos() {
	return duracaoSegundos;
}


public void setDuracaoSegundos(float duracaoSegundos) {
	this.duracaoSegundos = duracaoSegundos;
}


}