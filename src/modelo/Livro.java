package modelo;

import java.util.ArrayList;
import java.util.List;

public class Livro {

    private String Titulo;
    private String Autor;
    private String ISBN;

    private List<Exemplar> Exemplares;

    public Livro(String titulo, String autor, String ISBN) {

        if (titulo == null || titulo.trim().isEmpty()
                || autor == null || autor.trim().isEmpty()
                || ISBN == null || ISBN.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Os dados do livro não podem ser nulos ou vazios."
            );
        }

        Titulo = titulo;
        Autor = autor;
        this.ISBN = ISBN;
        Exemplares = new ArrayList<Exemplar>();
    }


    public String getTitulo() {
        return Titulo;
    }

    public String getAutor() {
        return Autor;
    }

    public String getISBN() {
        return ISBN;
    }

    public List<Exemplar> getExemplares() {
        return Exemplares;
    }
}
