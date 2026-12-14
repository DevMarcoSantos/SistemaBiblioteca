package servico;
import modelo.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> LivrosBiblioteca;
    private List<Membro> CadastroMembros;
    private List<Emprestimo> RegistroEmprestimos;
    private List<Reserva> RegistroReservas;
    private List<Multa> RegistroMultas;


    public Biblioteca() {
        LivrosBiblioteca = new ArrayList<Livro>();
        CadastroMembros = new ArrayList<Membro>();
        RegistroEmprestimos = new ArrayList<Emprestimo>();
        RegistroReservas = new ArrayList<Reserva>();
        RegistroMultas = new ArrayList<Multa>();
    }


    //CADASTROS DA BIBLIOTECA E CONSULTAS---------------------------------------------------------

    public void cadastrarLivro(Livro livro) {
        if (livro == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um livro nulo.");
        }
        LivrosBiblioteca.add(livro);
    }

    public void cadastrarMembro(Membro membro) {
        if (membro == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um membro nulo.");
        }
        CadastroMembros.add(membro);
    }


    public void cadastrarExemplar(Livro livro, Exemplar exemplar) {

        if (livro == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um livro nulo.");
        }

        if (exemplar == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um exemplar nulo.");
        }

        if (LivrosBiblioteca.contains(livro)) {

            // VERIFICAR SE O CÓDIGO DE PATRIMÔNIO JÁ EXISTE
            for (Livro livroCadastrado : LivrosBiblioteca) {
                for (Exemplar exemplarCadastrado : livroCadastrado.getExemplares()) {

                    if (exemplarCadastrado.getCodigoPatrimonio()
                            .equals(exemplar.getCodigoPatrimonio())) {

                        System.out.println("Código de patrimônio já cadastrado.");
                        return;
                    }
                }
            }

            livro.getExemplares().add(exemplar);

        } else {
            System.out.println("Livro não cadastrado.");
        }
    }


    public List<Livro> consultarAcervo() {
        return LivrosBiblioteca;
    }

    public List<Multa> consultarMultas() {return RegistroMultas;}

    public List<Membro> consultarMembros() {return CadastroMembros;}

    public int contarEmprestimosAtivos(Membro membro) {

        if (membro == null) {
            throw new IllegalArgumentException("Membro nao pode ser nulo.");
        }

        int quantidade = 0;

        for (Emprestimo emprestimo : RegistroEmprestimos) {
            if (emprestimo.getMembro().getMatricula().equals(membro.getMatricula())
                    && emprestimo.estaAtivo()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    //TRATAMENTO DE MULTAS---------------------------------------------------------------------------

    public List<Multa> consultarMultasMembro(Membro membro){

        if (membro == null) {
            throw new IllegalArgumentException("Membro nao pode ser nulo.");
        }

        List<Multa> multasMembro = new ArrayList<Multa>();

        for(Multa multa : RegistroMultas){
            if(multa.getEmprestimo().getMembro().getMatricula().equals(membro.getMatricula())){
                multasMembro.add(multa);
            }
        }

        return multasMembro;
    }

    public boolean verificarMultaMembro(Membro membro) {
        List<Multa> multasMembro = consultarMultasMembro(membro);

        for (Multa multa : multasMembro) {
            if (!multa.getSituacaoMulta()) {                //PROCURA MULTA NAO PAGA
                return true;                    // TRUE INDICA PENDENCIA
            }
        }

        return false;               //FALSE INDICA SITUAÇÃO REGULAR
    }

    public void registrarPagamentoMulta(Membro membro, Multa multa) {

        if (multa == null) {
            throw new IllegalArgumentException("A multa nao pode ser nula.");
        }

        if (membro == null) {
            throw new IllegalArgumentException("O membro nao pode ser nulo.");
        }

        List<Multa> multasDoMembro = consultarMultasMembro(membro);

        if (!multasDoMembro.contains(multa)) {
            System.out.println("Não foi possível realizar o pagamento - A multa não pertence ao membro informado.");
        }
        else if (multa.getSituacaoMulta()) {
            System.out.println("Não foi possível realizar o pagamento - A multa informada já foi paga.");
        }
        else {
            multa.registrarPagamento();
            System.out.println("Multa paga com sucesso!");
        }
    }

    public List<Multa> consultarMultasPendentes(Membro membro){

        if (membro == null) {
            throw new IllegalArgumentException("Membro nao pode ser nulo.");
        }

        List<Multa> multasDoMembro = consultarMultasMembro(membro);
        List<Multa> multasPendentesDoMembro = new ArrayList<>();

        for(Multa multa : multasDoMembro){
            if(!multa.getSituacaoMulta()){
                multasPendentesDoMembro.add(multa);
            }
        }

        return multasPendentesDoMembro;
    }

    //EMPRESTIMO E DEVOLUÇÃO----------------------------------------------------------------------------------------


    public void realizarEmprestimo(Exemplar exemplar, Membro membro, LocalDateTime dataRetirada) {

        if (exemplar == null) {
            throw new IllegalArgumentException("Não é possível realizar um empréstimo com exemplar nulo.");
        }

        if (membro == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um membro nulo.");
        }

        if (dataRetirada == null) {
            throw new IllegalArgumentException("A data não pode ser nula.");
        }

        if (!CadastroMembros.contains(membro)) {
            System.out.println("Não foi possível realizar o empréstimo - Membro não cadastrado.");
            return;
        }

        boolean exemplarCadastrado = false;

        for (Livro livro : LivrosBiblioteca) {
            if (livro.getExemplares().contains(exemplar)) {
                exemplarCadastrado = true;
                break;
            }
        }

        if (!exemplarCadastrado) {
            System.out.println("Não foi possível realizar o empréstimo - Exemplar não cadastrado.");
            return;
        }

        if (exemplar.getEmprestado()) {
            System.out.println("Não foi possível realizar o empréstimo - O exemplar já está emprestado.");
        } else {
            if (contarEmprestimosAtivos(membro) >= 3) {
                System.out.println("Não foi possível realizar o empréstimo - O membro já excedeu o limite de empréstimos.");
            } else {
                if (verificarMultaMembro(membro)) {
                    System.out.println("Não foi possível realizar o empréstimo - O membro possui multas em aberto.");
                } else {
                    exemplar.emprestar();

                    Emprestimo emprestimo = new Emprestimo(exemplar, membro, dataRetirada);

                    RegistroEmprestimos.add(emprestimo);

                    System.out.println("Empréstimo realizado com sucesso");
                    System.out.println("Prazo para devolução: " + emprestimo.getPrazoDevolucao());
                }
            }
        }
    }


    public Emprestimo localizarEmprestimoAtivo(Exemplar exemplar){

        if (exemplar == null) {
            throw new IllegalArgumentException("Não é possível localizar um Exemplar nulo.");
        }

        for(Emprestimo emprestimo : RegistroEmprestimos){
            if(emprestimo.getExemplar().getCodigoPatrimonio().equals(exemplar.getCodigoPatrimonio()) && emprestimo.estaAtivo()){
                return emprestimo;
            }
        }
        return null;
    }

    public void realizarDevolucao(Exemplar exemplar, LocalDateTime dataDevolucao){

        if (exemplar == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um Exemplar nulo.");
        }

        if (dataDevolucao == null) {
            throw new IllegalArgumentException("A data não pode ser nula.");
        }

        Emprestimo emprestimo = localizarEmprestimoAtivo(exemplar);

        if(emprestimo == null){
            System.out.println("Não foi possível realizar a devolução - Empréstimo não encontrado");
        }
        else{
            emprestimo.setDataDevolucao(dataDevolucao);
            exemplar.devolver();
            System.out.println("Devolução registrada com sucesso!");

            int diasAtraso = emprestimo.calcularDiasAtraso();

            if(diasAtraso > 0){
                Multa multa = new Multa(emprestimo, diasAtraso);
                RegistroMultas.add(multa);
                System.out.println("A devolução está " + diasAtraso + " dias atrasada e gerou uma multa de R$" + multa.getValorTotal());
            }
        }
    }

    //TRATAMENTO DE RESERVAS------------------------------------------------------------------------------------------

    public boolean verificarDisponibilidade(Livro livro) {

        if (livro == null) {
            throw new IllegalArgumentException("Não é possível verificar um livro nulo.");
        }

        for (Exemplar exemplar : livro.getExemplares()) {
            if (!exemplar.getEmprestado()) {
                return true;
            }
        }

        return false;
    }


    public void realizarReserva(Livro livro, Membro membro) {

        if (livro == null) {
            throw new IllegalArgumentException("Não é possível reservar um livro nulo.");
        }

        if (membro == null) {
            throw new IllegalArgumentException("O membro não pode ser nulo.");
        }

        if (LivrosBiblioteca.contains(livro)) {
            if (CadastroMembros.contains(membro)) {

                // VERIFICAR SE O MEMBRO JÁ POSSUI RESERVA PARA ESTE LIVRO
                for (Reserva reserva : RegistroReservas) {
                    if (reserva.getMembro().getMatricula().equals(membro.getMatricula())
                            && reserva.getLivro().getISBN().equals(livro.getISBN())) {

                        System.out.println("O membro já possui uma reserva para este livro.");
                        return;
                    }
                }

                if (verificarDisponibilidade(livro)) {
                    System.out.println("O livro informado possui exemplares disponíveis, realize o empréstimo.");
                } else {
                    Reserva reserva = new Reserva(
                            livro, membro, LocalDateTime.now()
                    );

                    RegistroReservas.add(reserva);

                    System.out.println("Reserva registrada!");
                    System.out.println("Solicitante: " + membro.getNome());
                    System.out.println("Livro solicitado: " + livro.getTitulo());
                }

            } else {
                System.out.println("O membro informado não possui cadastro na biblioteca.");
            }

        } else {
            System.out.println("O livro informado não existe no acervo da biblioteca.");
        }
    }


    public List<Reserva> consultarReservasMembro(Membro membro) {

        if (membro == null) {
            throw new IllegalArgumentException("Membro nao pode ser nulo.");
        }

        List<Reserva> ReservasDoMembro = new ArrayList<>();

        for(Reserva reserva : RegistroReservas){
            if(reserva.getMembro().getMatricula().equals(membro.getMatricula())){
                ReservasDoMembro.add(reserva);
            }
        }

        return ReservasDoMembro;
    }

    public List<Reserva> consultarReservas(){return RegistroReservas;}

    public void cancelarReserva(Membro membro, Reserva reserva){

        if (reserva == null) {
            throw new IllegalArgumentException("Não é possível cancelar uma reserva nula.");
        }

        if (membro == null) {
            throw new IllegalArgumentException("O membro nao pode ser nulo.");
        }

        List<Reserva> ReservasdoMembro = consultarReservasMembro(membro);

        if(!ReservasdoMembro.contains(reserva)){
            System.out.println("A reserva informada nao pertence ao membro ou nao existe");
        }
        else {
            RegistroReservas.remove(reserva);
            System.out.println("Reserva cancelada com sucesso.");
        }
    }
}