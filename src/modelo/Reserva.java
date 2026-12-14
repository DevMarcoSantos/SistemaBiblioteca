package modelo;

import java.time.LocalDateTime;

public class Reserva {

    private Livro livro;
    private Membro membro;
    private LocalDateTime DataReserva;


    public Reserva(Livro livro, Membro membro, LocalDateTime dataReserva) {

        if (livro == null || membro == null || dataReserva == null) {
            throw new IllegalArgumentException("Os dados da reserva não podem ser nulos.");
        }

        this.livro = livro;
        this.membro = membro;
        DataReserva = dataReserva;
    }

    public Livro getLivro() {
        return livro;
    }

    public Membro getMembro() {
        return membro;
    }

    public LocalDateTime getDataReserva() {
        return DataReserva;
    }
}
