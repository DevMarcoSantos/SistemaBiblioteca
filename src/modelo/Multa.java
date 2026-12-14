package modelo;

public class Multa {

    private Emprestimo emprestimo;
    private int DiasAtraso;
    private static final double ValorPorDia = 2.00;
    private double ValorTotal;
    private boolean paga;


    public Multa(Emprestimo emprestimo, int diasAtraso) {

        if (diasAtraso <= 0) {
            throw new IllegalArgumentException(
                    "A multa deve possuir pelo menos um dia de atraso."
            );
        }

        if (emprestimo == null) {
            throw new IllegalArgumentException(
                    "O empréstimo da multa não pode ser nulo."
            );
        }

        this.emprestimo = emprestimo;
        DiasAtraso = diasAtraso;
        ValorTotal = ValorPorDia * DiasAtraso;
        paga = false;
    }

    public double getValorTotal() {
        return ValorTotal;
    }

    public double getValorPorDia() {
        return ValorPorDia;
    }

    public int getDiasAtraso() {
        return DiasAtraso;
    }

    public Emprestimo getEmprestimo() {
        return emprestimo;
    }

    public boolean getSituacaoMulta() {return paga;}

    public void registrarPagamento() {
        if (paga) {
            return;
        }

        this.paga = true;
    }
}
