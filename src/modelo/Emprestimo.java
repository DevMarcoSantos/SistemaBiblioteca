package modelo;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Emprestimo {

    private Exemplar exemplar;
    private Membro membro;
    private LocalDateTime DataRetirada;
    private LocalDateTime DataDevolucao;
    private LocalDateTime PrazoDevolucao;

    public Emprestimo(Exemplar exemplar, Membro membro, LocalDateTime dataRetirada) {

        if (exemplar == null || membro == null || dataRetirada == null) {
            throw new IllegalArgumentException(
                    "Os dados do empréstimo não podem ser nulos."
            );
        }

        this.exemplar = exemplar;
        this.membro = membro;
        DataRetirada = dataRetirada;
        PrazoDevolucao = dataRetirada.plusDays(14);
    }

    public LocalDateTime getPrazoDevolucao() {
        return PrazoDevolucao;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public Membro getMembro() {
        return membro;
    }

    public LocalDateTime getDataRetirada() {
        return DataRetirada;
    }

    public LocalDateTime getDataDevolucao() {
        return DataDevolucao;
    }


    public void setDataDevolucao(LocalDateTime dataDevolucao) {
        if (dataDevolucao == null) {
            throw new IllegalArgumentException(
                    "A data de devolução não pode ser nula."
            );
        }

        if (dataDevolucao.isBefore(DataRetirada)) {
            throw new IllegalArgumentException(
                    "A data de devolução não pode ser anterior à retirada."
            );
        }

        DataDevolucao = dataDevolucao;
    }

    public boolean estaAtivo(){
        return this.DataDevolucao == null;
    }

    public int calcularDiasAtraso(){
        if(estaAtivo()){
            return 0;
        }
        else{
            if(DataDevolucao.isBefore(PrazoDevolucao)){
                return 0;
            }
            else{
                long diasAtraso = ChronoUnit.DAYS.between(PrazoDevolucao.toLocalDate(), DataDevolucao.toLocalDate());
                return (int) diasAtraso;
            }
        }
    }
}
