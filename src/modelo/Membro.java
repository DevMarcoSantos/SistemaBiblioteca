package modelo;

public abstract class Membro {

    private String Nome;
    private String Matricula;

    public Membro(String nome, String matricula) {
        Nome = nome;
        Matricula = matricula;
    }

    public String getNome() {
        return Nome;
    }

    public String getMatricula() {
        return Matricula;
    }
}
