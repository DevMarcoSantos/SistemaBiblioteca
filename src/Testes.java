//ARQUIVO DESTINADO A TESTAR AS FUNCIONALIDADES IMPLEMENTADAS NA OOP

import modelo.*;
import servico.Biblioteca;

import java.time.LocalDateTime;
import java.util.List;

public class Testes {

    public static void main(String[] args){

        Biblioteca biblioteca = new Biblioteca();
        Livro livro1 = new Livro("1984", "George Orwell", "8535914846");

        biblioteca.cadastrarLivro(livro1);
        List<Livro> acervo = biblioteca.consultarAcervo();

        for (Livro livro : acervo){
            System.out.println(livro.getTitulo());
        }

        //TESTE

        Membro membro = new Aluno("Marco", "12345");

        Exemplar exemplar1 = new Exemplar("001", "Bom");
        Exemplar exemplar2 = new Exemplar("002", "Bom");
        Exemplar exemplar3 = new Exemplar("003", "Bom");

        biblioteca.cadastrarMembro(membro);

        biblioteca.cadastrarExemplar(livro1, exemplar1);
        biblioteca.cadastrarExemplar(livro1, exemplar2);
        biblioteca.cadastrarExemplar(livro1, exemplar3);

        LocalDateTime retirada = LocalDateTime.of(2026, 1, 1, 10, 0);

        biblioteca.realizarEmprestimo(exemplar1, membro, retirada);
        biblioteca.realizarEmprestimo(exemplar2, membro, retirada);
        biblioteca.realizarEmprestimo(exemplar3, membro, retirada);

        // Devolução antecipada
        biblioteca.realizarDevolucao(
                exemplar1,
                LocalDateTime.of(2026, 1, 14, 10, 0)
        );

        // Devolução no prazo
        biblioteca.realizarDevolucao(
                exemplar2,
                LocalDateTime.of(2026, 1, 15, 10, 0)
        );

        // Devolução com 3 dias de atraso
        biblioteca.realizarDevolucao(
                exemplar3,
                LocalDateTime.of(2026, 1, 18, 10, 0)
        );


        //TESTE MULTA PENDENTE

        System.out.println("\n--- TESTE 1: MULTA PENDENTE ---");

        biblioteca.realizarEmprestimo(
                exemplar1,
                membro,
                LocalDateTime.of(2026, 1, 20, 10, 0)
        );


        System.out.println("\n--- TESTE 2: PAGAMENTO DA MULTA ---");

        biblioteca.consultarMultas().get(0).registrarPagamento();

        System.out.println("Multa paga: " +
                biblioteca.consultarMultas().get(0).getSituacaoMulta());

        System.out.println("\n--- TESTE 3: EMPRÉSTIMO APÓS PAGAMENTO ---");

        biblioteca.realizarEmprestimo(
                exemplar1,
                membro,
                LocalDateTime.of(2026, 1, 20, 10, 0)
        );


        System.out.println("\n--- TESTE 4: SEGUNDA MULTA ---");

        biblioteca.realizarDevolucao(
                exemplar1,
                LocalDateTime.of(2026, 2, 7, 10, 0)
        );

        System.out.println("\n--- TESTE 5: BLOQUEIO COM MULTA PENDENTE ---");

        biblioteca.realizarEmprestimo(
                exemplar2,
                membro,
                LocalDateTime.of(2026, 2, 8, 10, 0)
        );

        System.out.println("\n--- CONSULTA DE MULTAS DO MEMBRO ---");

        List<Multa> multas = biblioteca.consultarMultasMembro(membro);

        for (Multa multa : multas) {
            System.out.println(
                    "Valor: R$ " + multa.getValorTotal() +
                            " | Paga: " + multa.getSituacaoMulta()
            );
        }

        //TESTE PAGAMENTO DE MULTAS


        System.out.println("\n--- TESTE 6: PAGAMENTO INDIVIDUAL ---");

// Recupera as multas do membro
        List<Multa> multasMembro = biblioteca.consultarMultasMembro(membro);

// Seleciona a segunda multa (ainda pendente)
        Multa multaPendente = multasMembro.get(1);

// Registra o pagamento
        biblioteca.registrarPagamentoMulta(membro, multaPendente);

// Confirma a situação
        System.out.println("Situação da multa: " +
                multaPendente.getSituacaoMulta());


// TESTE 7: TENTATIVA DE PAGAMENTO DUPLICADO

        System.out.println("\n--- TESTE 7: PAGAMENTO DUPLICADO ---");

        biblioteca.registrarPagamentoMulta(membro, multaPendente);


// TESTE 8: MULTA DE OUTRO MEMBRO

        System.out.println("\n--- TESTE 8: MULTA DE OUTRO MEMBRO ---");

        Membro outroMembro = new Aluno("Carlos", "999");

        biblioteca.registrarPagamentoMulta(outroMembro, multaPendente);


        //TESTE CONSULTA DE MULTAS PENDENTES


        System.out.println("\n--- TESTE 9: MULTAS PAGAS E PENDENTES ---");

// PRIMEIRO EMPRÉSTIMO: GERAR A PRIMEIRA MULTA
        biblioteca.realizarEmprestimo(
                exemplar1,
                membro,
                LocalDateTime.of(2026, 1, 1, 10, 0)
        );

        biblioteca.realizarDevolucao(
                exemplar1,
                LocalDateTime.of(2026, 1, 20, 10, 0)
        );

// Consultar multas do membro
        List<Multa> multasMembro2 =
                biblioteca.consultarMultasMembro(membro);

// Pagar a primeira multa
        Multa primeiraMulta = multasMembro2.get(multasMembro2.size() - 1);

        biblioteca.registrarPagamentoMulta(membro, primeiraMulta);


// SEGUNDO EMPRÉSTIMO: GERAR A SEGUNDA MULTA
        biblioteca.realizarEmprestimo(
                exemplar2,
                membro,
                LocalDateTime.of(2026, 1, 21, 10, 0)
        );

        biblioteca.realizarDevolucao(
                exemplar2,
                LocalDateTime.of(2026, 2, 10, 10, 0)
        );


// CONSULTAR SOMENTE AS MULTAS PENDENTES
        System.out.println("\n--- RESULTADO DA CONSULTA ---");

        List<Multa> multasPendentes =
                biblioteca.consultarMultasPendentes(membro);

        for (Multa multa : multasPendentes) {
            System.out.println(
                    "Valor: R$ " + multa.getValorTotal() +
                            " | Dias de atraso: " + multa.getDiasAtraso() +
                            " | Paga: " + multa.getSituacaoMulta()
            );
        }

        System.out.println("Total de multas pendentes: " +
                multasPendentes.size());


// PREPARAÇÃO DOS TESTES DE RESERVA

        Membro membroReserva = new Aluno("Carlos", "999");

        biblioteca.cadastrarMembro(membroReserva);

// LIVRO 2: TODOS OS EXEMPLARES EMPRESTADOS

        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", "9788535910663");

        Exemplar exemplar4 = new Exemplar("004", "Bom");
        Exemplar exemplar5 = new Exemplar("005", "Bom");

        biblioteca.cadastrarLivro(livro2);
        biblioteca.cadastrarExemplar(livro2, exemplar4);
        biblioteca.cadastrarExemplar(livro2, exemplar5);

// LIVRO 3: EXEMPLARES MISTOS

        Livro livro3 = new Livro("O Cortiço", "Aluísio Azevedo", "9788535914846");

        Exemplar exemplar6 = new Exemplar("006", "Bom");
        Exemplar exemplar7 = new Exemplar("007", "Bom");
        Exemplar exemplar8 = new Exemplar("008", "Bom");

        biblioteca.cadastrarLivro(livro3);
        biblioteca.cadastrarExemplar(livro3, exemplar6);
        biblioteca.cadastrarExemplar(livro3, exemplar7);
        biblioteca.cadastrarExemplar(livro3, exemplar8);

// EMPRESTAR TODOS OS EXEMPLARES DO LIVRO 2

        biblioteca.realizarEmprestimo(exemplar4, membroReserva, LocalDateTime.now());
        biblioteca.realizarEmprestimo(exemplar5, membroReserva, LocalDateTime.now());

// EMPRESTAR DOIS EXEMPLARES DO LIVRO 3

        biblioteca.realizarEmprestimo(exemplar6, membroReserva, LocalDateTime.now());
        biblioteca.realizarEmprestimo(exemplar7, membroReserva, LocalDateTime.now());


//TESTE DE RESERVA



// TESTE 10: LIVRO COM EXEMPLARES DISPONÍVEIS

        System.out.println("\n--- TESTE 10: RESERVA COM EXEMPLAR DISPONÍVEL ---");

        biblioteca.realizarReserva(livro1, membro);


// TESTE 11: TODOS OS EXEMPLARES EMPRESTADOS

        System.out.println("\n--- TESTE 11: RESERVA SEM EXEMPLARES DISPONÍVEIS ---");

        biblioteca.realizarReserva(livro2, membroReserva);


// TESTE 12: EXEMPLARES MISTOS

        System.out.println("\n--- TESTE 12: RESERVA COM EXEMPLARES MISTOS ---");

        biblioteca.realizarReserva(livro3, membroReserva);


        //TESTES DE CONSULTA RESERVA

        // TESTE 13: CONSULTA DE TODAS AS RESERVAS

        System.out.println("\n--- TESTE 13: TODAS AS RESERVAS ---");

        for (Reserva reserva : biblioteca.consultarReservas()) {
            System.out.println(
                    "Livro: " + reserva.getLivro().getTitulo() +
                            " | Membro: " + reserva.getMembro().getNome()
            );
        }


// TESTE 14: CONSULTA DE RESERVAS DO MEMBRO

        System.out.println("\n--- TESTE 14: RESERVAS DO MEMBRO ---");

        List<Reserva> reservasMembro =
                biblioteca.consultarReservasMembro(membroReserva);

        for (Reserva reserva : reservasMembro) {
            System.out.println("Livro: " + reserva.getLivro().getTitulo());
        }


// TESTE 15: MEMBRO SEM RESERVAS

        System.out.println("\n--- TESTE 15: MEMBRO SEM RESERVAS ---");

        List<Reserva> reservasSemRegistro =
                biblioteca.consultarReservasMembro(membro);

        System.out.println("Total de reservas: " + reservasSemRegistro.size());

// TESTES CANCELAMENTO DE RESERVAS


// TESTE 16: CANCELAMENTO DE RESERVA

        System.out.println("\n--- TESTE 16: CANCELAMENTO DE RESERVA ---");

        List<Reserva> reservasCarlos =
                biblioteca.consultarReservasMembro(membroReserva);

        Reserva reservaCarlos = reservasCarlos.get(0);

        biblioteca.cancelarReserva(membroReserva, reservaCarlos);


// TESTE 17: TENTATIVA DE CANCELAR RESERVA JÁ CANCELADA

        System.out.println("\n--- TESTE 17: CANCELAMENTO DUPLICADO ---");

        biblioteca.cancelarReserva(membroReserva, reservaCarlos);


// TESTE 18: CANCELAMENTO POR OUTRO MEMBRO

        System.out.println("\n--- TESTE 18: CANCELAMENTO POR OUTRO MEMBRO ---");

        biblioteca.cancelarReserva(membro, reservaCarlos);


// CONFIRMAR REMOÇÃO

        System.out.println("\nTotal de reservas: " +
                biblioteca.consultarReservas().size());



        //TESTE DE POLIMORFISMO


        System.out.println("\n--- TESTE DE POLIMORFISMO ---");

        Membro aluno = new Aluno("Marco", "12345");
        Membro professor = new Professor("João", "12346");
        Membro funcionario = new Funcionario("Carlos", "12347");

        biblioteca.cadastrarMembro(aluno);
        biblioteca.cadastrarMembro(professor);
        biblioteca.cadastrarMembro(funcionario);

        for (Membro membroTeste : biblioteca.consultarMembros()) {
            System.out.println(
                    membroTeste.getNome() + " - " + membroTeste.getMatricula()
            );
        }



        // TESTES DE EXCEÇÕES DA CLASSE BIBLIOTECA

        System.out.println("\n--- TESTES DE EXCEÇÕES: BIBLIOTECA ---");

        // TESTE 1: CADASTRAR LIVRO NULO

        System.out.println("\n--- TESTE 1: LIVRO NULO ---");

        try {
            biblioteca.cadastrarLivro(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 2: CADASTRAR MEMBRO NULO

        System.out.println("\n--- TESTE 2: MEMBRO NULO ---");

        try {
            biblioteca.cadastrarMembro(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 3: CADASTRAR EXEMPLAR COM LIVRO NULO

        System.out.println("\n--- TESTE 3: LIVRO NULO NO CADASTRO DE EXEMPLAR ---");

        try {
            biblioteca.cadastrarExemplar(null, exemplar1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 4: CADASTRAR EXEMPLAR NULO

        System.out.println("\n--- TESTE 4: EXEMPLAR NULO ---");

        try {
            biblioteca.cadastrarExemplar(livro1, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 5: CONTAR EMPRÉSTIMOS COM MEMBRO NULO

        System.out.println("\n--- TESTE 5: CONTAGEM COM MEMBRO NULO ---");

        try {
            biblioteca.contarEmprestimosAtivos(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 6: CONSULTAR MULTAS COM MEMBRO NULO

        System.out.println("\n--- TESTE 6: CONSULTA DE MULTAS COM MEMBRO NULO ---");

        try {
            biblioteca.consultarMultasMembro(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 7: VERIFICAR MULTAS COM MEMBRO NULO

        System.out.println("\n--- TESTE 7: VERIFICAÇÃO DE MULTA COM MEMBRO NULO ---");

        try {
            biblioteca.verificarMultaMembro(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 8: PAGAMENTO COM MULTA NULA

        System.out.println("\n--- TESTE 8: PAGAMENTO COM MULTA NULA ---");

        try {
            biblioteca.registrarPagamentoMulta(membro, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 9: PAGAMENTO COM MEMBRO NULO

        System.out.println("\n--- TESTE 9: PAGAMENTO COM MEMBRO NULO ---");

        try {
            Multa multaTeste = biblioteca.consultarMultas().get(0);
            biblioteca.registrarPagamentoMulta(null, multaTeste);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 10: CONSULTAR MULTAS PENDENTES COM MEMBRO NULO

        System.out.println("\n--- TESTE 10: MULTAS PENDENTES COM MEMBRO NULO ---");

        try {
            biblioteca.consultarMultasPendentes(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 11: EMPRÉSTIMO COM EXEMPLAR NULO

        System.out.println("\n--- TESTE 11: EMPRÉSTIMO COM EXEMPLAR NULO ---");

        try {
            biblioteca.realizarEmprestimo(null, membro, LocalDateTime.now());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 12: EMPRÉSTIMO COM MEMBRO NULO

        System.out.println("\n--- TESTE 12: EMPRÉSTIMO COM MEMBRO NULO ---");

        try {
            biblioteca.realizarEmprestimo(exemplar1, null, LocalDateTime.now());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 13: EMPRÉSTIMO COM DATA NULA

        System.out.println("\n--- TESTE 13: EMPRÉSTIMO COM DATA NULA ---");

        try {
            biblioteca.realizarEmprestimo(exemplar1, membro, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 14: LOCALIZAR EMPRÉSTIMO COM EXEMPLAR NULO

        System.out.println("\n--- TESTE 14: LOCALIZAR EMPRÉSTIMO COM EXEMPLAR NULO ---");

        try {
            biblioteca.localizarEmprestimoAtivo(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 15: DEVOLUÇÃO COM EXEMPLAR NULO

        System.out.println("\n--- TESTE 15: DEVOLUÇÃO COM EXEMPLAR NULO ---");

        try {
            biblioteca.realizarDevolucao(null, LocalDateTime.now());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 16: DEVOLUÇÃO COM DATA NULA

        System.out.println("\n--- TESTE 16: DEVOLUÇÃO COM DATA NULA ---");

        try {
            biblioteca.realizarDevolucao(exemplar1, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 17: VERIFICAR DISPONIBILIDADE COM LIVRO NULO

        System.out.println("\n--- TESTE 17: DISPONIBILIDADE COM LIVRO NULO ---");

        try {
            biblioteca.verificarDisponibilidade(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 18: RESERVA COM LIVRO NULO

        System.out.println("\n--- TESTE 18: RESERVA COM LIVRO NULO ---");

        try {
            biblioteca.realizarReserva(null, membro);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 19: RESERVA COM MEMBRO NULO

        System.out.println("\n--- TESTE 19: RESERVA COM MEMBRO NULO ---");

        try {
            biblioteca.realizarReserva(livro1, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 20: CONSULTAR RESERVAS COM MEMBRO NULO

        System.out.println("\n--- TESTE 20: CONSULTA DE RESERVAS COM MEMBRO NULO ---");

        try {
            biblioteca.consultarReservasMembro(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 21: CANCELAMENTO COM RESERVA NULA

        System.out.println("\n--- TESTE 21: CANCELAMENTO COM RESERVA NULA ---");

        try {
            biblioteca.cancelarReserva(membro, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }


        // TESTE 22: CANCELAMENTO COM MEMBRO NULO

        System.out.println("\n--- TESTE 22: CANCELAMENTO COM MEMBRO NULO ---");

        try {
            biblioteca.cancelarReserva(null, reservaCarlos);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro identificado: " + e.getMessage());
        }
    }
}