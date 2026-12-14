package modelo;

public class Exemplar {

    private String CodigoPatrimonio;
    private String Estado;
    private boolean Emprestado;

    public Exemplar(String codigoPatrimonio, String estado) {
        if (codigoPatrimonio == null || estado == null) {
            throw new IllegalArgumentException(
                    "Os dados do exemplar não podem ser nulos."
            );
        }
        CodigoPatrimonio = codigoPatrimonio;
        Estado = estado;
        Emprestado = false;
    }

    public String getCodigoPatrimonio() {
        return CodigoPatrimonio;
    }

    public String getEstado() {
        return Estado;
    }

    public boolean getEmprestado() {
        return Emprestado;
    }

    public void emprestar() {
        Emprestado = true;
    }

    public void devolver() {
        Emprestado = false;
    }
}
