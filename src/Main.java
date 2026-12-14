import modelo.*;
import servico.Biblioteca;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import java.util.Objects;

void main() {

    Scanner sc = new Scanner(System.in);
    String senha = "biblio1234";
    //double multaPorDia = 2;
    int escolha = 0;


    Biblioteca biblioteca = new Biblioteca();

    // CADASTRO DOS LIVROS
    Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", "9788535910663");
    Livro livro2 = new Livro("1984", "George Orwell", "8535914846");
    Livro livro3 = new Livro("Memorias postumas de bras cubas", "Machado de Assis", "9788535914662");
    Livro livro4 = new Livro("Grande Sertao Veredas", "Joao Guimaraes Rosa", "9788520923251");

    biblioteca.cadastrarLivro(livro1);
    biblioteca.cadastrarLivro(livro2);
    biblioteca.cadastrarLivro(livro3);
    biblioteca.cadastrarLivro(livro4);

    // CADASTRO DOS MEMBROS
    Membro membro1 = new Funcionario("Ricardo", "2026201482");
    Membro membro2 = new Professor("Maria", "2026203915");
    Membro membro3 = new Aluno("Claudia", "2026207409");
    Membro membro4 = new Aluno("Calebe", "2026208631");

    biblioteca.cadastrarMembro(membro1);
    biblioteca.cadastrarMembro(membro2);
    biblioteca.cadastrarMembro(membro3);
    biblioteca.cadastrarMembro(membro4);

    // CADASTRO DOS EXEMPLARES

    // Dom Casmurro
    Exemplar exemplar1 = new Exemplar("001", "Bom");
    Exemplar exemplar2 = new Exemplar("002", "Bom");
    Exemplar exemplar3 = new Exemplar("003", "Bom");

    biblioteca.cadastrarExemplar(livro1, exemplar1);
    biblioteca.cadastrarExemplar(livro1, exemplar2);
    biblioteca.cadastrarExemplar(livro1, exemplar3);

    // 1984
    Exemplar exemplar4 = new Exemplar("004", "Bom");
    Exemplar exemplar5 = new Exemplar("005", "Bom");

    biblioteca.cadastrarExemplar(livro2, exemplar4);
    biblioteca.cadastrarExemplar(livro2, exemplar5);

    // Memorias postumas de bras cubas
    Exemplar exemplar6 = new Exemplar("006", "Bom");
    Exemplar exemplar7 = new Exemplar("007", "Bom");
    Exemplar exemplar8 = new Exemplar("008", "Bom");
    Exemplar exemplar9 = new Exemplar("009", "Bom");

    biblioteca.cadastrarExemplar(livro3, exemplar6);
    biblioteca.cadastrarExemplar(livro3, exemplar7);
    biblioteca.cadastrarExemplar(livro3, exemplar8);
    biblioteca.cadastrarExemplar(livro3, exemplar9);

    // Grande Sertao Veredas
    Exemplar exemplar10 = new Exemplar("010", "Bom");
    Exemplar exemplar11 = new Exemplar("011", "Bom");

    biblioteca.cadastrarExemplar(livro4, exemplar10);
    biblioteca.cadastrarExemplar(livro4, exemplar11);


    // REGISTRO DE EMPRESTIMOS ATIVOS
    LocalDateTime agora = LocalDateTime.now();

    biblioteca.realizarEmprestimo(exemplar1, membro1, agora.minusDays(2));
    biblioteca.realizarEmprestimo(exemplar2, membro2, agora.minusDays(3));

    biblioteca.realizarEmprestimo(exemplar4, membro3, agora.minusDays(2));
    biblioteca.realizarEmprestimo(exemplar5, membro4, agora.minusDays(3));

    biblioteca.realizarEmprestimo(exemplar6, membro1, agora.minusDays(4));
    biblioteca.realizarEmprestimo(exemplar7, membro2, agora.minusDays(4));
    biblioteca.realizarEmprestimo(exemplar8, membro3, agora.minusDays(5));


    // REGISTRO DE MULTAS
    // Primeiro empréstimo com atraso: multa gerada e paga.
    biblioteca.realizarEmprestimo(exemplar9, membro4, agora.minusDays(20));
    biblioteca.realizarDevolucao(exemplar9, agora.minusDays(1));

    List<Multa> multasCalebe = biblioteca.consultarMultasMembro(membro4);

    if (!multasCalebe.isEmpty()) {
        biblioteca.registrarPagamentoMulta(membro4, multasCalebe.get(0));
    }

    // Segundo empréstimo com atraso: gera uma multa pendente.
    biblioteca.realizarEmprestimo(exemplar9, membro4, agora.minusDays(20));
    biblioteca.realizarDevolucao(exemplar9, agora.minusDays(1));


    // REGISTRO DE RESERVA
    // Os dois exemplares de 1984 estão emprestados.
    biblioteca.realizarReserva(livro2, membro1);


    System.out.println("\n---------------------------------------------------------\n");

    //MENU
    do {
        String tentativa_senha = "";

        System.out.println("=== SISTEMA DE GESTÃO BIBLIOTECA 1.1.0 ===");
        System.out.print("Informe seu nível de acesso (Administrador - 1 / usuario - 2 / SAIR - 3): ");
        escolha = sc.nextInt();
        sc.nextLine();   // limpa o buffer do scanner - evita bug de duplicar a mensagem

        if (escolha == 1) {
            int tentativas = 0;
            while (tentativas < 3) {
                int tentativas_restantes = 2 - tentativas;
                System.out.print("Informe a senha de acesso para Administrador ou digite SAIR para voltar ao menu: ");
                tentativa_senha = sc.nextLine();

                if (Objects.equals(tentativa_senha, senha)) {
                    int opcao_adm = 0;
                    while (opcao_adm != 11) {
                        System.out.println("Você logou como ADMINISTRADOR");
                        System.out.println("Selecione uma opção: ");
                        System.out.println("1- Consultar acervo");
                        System.out.println("2- Realizar emprestimo");
                        System.out.println("3- Realizar devolução");
                        System.out.println("4- Consultar multas");
                        System.out.println("5- Cadastrar Livro");
                        System.out.println("6- Cadastrar usuario");
                        System.out.println("7- Consultar reservas");
                        System.out.println("8- Consultar situação do membro");
                        System.out.println("9- Registrar pagamento de multa");
                        System.out.println("10- Cancelar reserva");
                        System.out.println("11- Logout");
                        opcao_adm = sc.nextInt();
                        sc.nextLine();

                        switch (opcao_adm) {

                            case 1:
                                System.out.println("Você escolheu - Consultar acervo");
                                System.out.println("-------------------------------------------");
                                System.out.print("Digite o título do livro a ser buscado: ");
                                String busca = sc.nextLine();

                                Livro livroEncontrado = null;

                                for (Livro livro : biblioteca.consultarAcervo()) {
                                    if (livro.getTitulo().equalsIgnoreCase(busca)) {
                                        livroEncontrado = livro;
                                        break;
                                    }
                                }

                                if (livroEncontrado != null) {
                                    int qtdDisponiveis = 0;

                                    for (Exemplar exemplar : livroEncontrado.getExemplares()) {
                                        if (!exemplar.getEmprestado()) {
                                            qtdDisponiveis++;
                                        }
                                    }

                                    System.out.println("-------------------------------------------");
                                    System.out.println("*** RESULTADO ***");
                                    System.out.println("Título: " + livroEncontrado.getTitulo());
                                    System.out.println("Autor: " + livroEncontrado.getAutor());
                                    System.out.println("Exemplares disponíveis: " + qtdDisponiveis);
                                    System.out.println("-------------------------------------------");
                                } else {
                                    System.out.println("O livro " + busca + " não está cadastrado na biblioteca.");
                                }
                                break;

                            case 2: {
                                System.out.println("Você escolheu - Realizar empréstimo");
                                System.out.println("------------------------------------");
                                System.out.print("Informe o título do livro a ser emprestado: ");
                                String tituloEmprestimo = sc.nextLine();

                                Livro livroSelecionado = null;

                                // LOCALIZAR LIVRO
                                for (Livro livro : biblioteca.consultarAcervo()) {
                                    if (livro.getTitulo().equalsIgnoreCase(tituloEmprestimo)) {
                                        livroSelecionado = livro;
                                        break;
                                    }
                                }

                                if (livroSelecionado != null) {

                                    System.out.print("Informe o nome do usuário que receberá o livro: ");
                                    String nomeUsuario = sc.nextLine();

                                    Membro membroSelecionado = null;

                                    // LOCALIZAR MEMBRO
                                    for (Membro membro : biblioteca.consultarMembros()) {
                                        if (membro.getNome().equalsIgnoreCase(nomeUsuario)) {
                                            membroSelecionado = membro;
                                            break;
                                        }
                                    }

                                    if (membroSelecionado != null) {

                                        Exemplar exemplarDisponivel = null;

                                        // LOCALIZAR EXEMPLAR DISPONÍVEL
                                        for (Exemplar exemplar : livroSelecionado.getExemplares()) {
                                            if (!exemplar.getEmprestado()) {
                                                exemplarDisponivel = exemplar;
                                                break;
                                            }
                                        }

                                        if (exemplarDisponivel != null) {

                                            // REALIZAR EMPRÉSTIMO
                                            biblioteca.realizarEmprestimo(
                                                    exemplarDisponivel,
                                                    membroSelecionado,
                                                    LocalDateTime.now()
                                            );

                                            if (exemplarDisponivel.getEmprestado()) {
                                                System.out.println("---- DADOS DO EMPRÉSTIMO ----");
                                                System.out.println("Livro: " + livroSelecionado.getTitulo());
                                                System.out.println("Usuário: " + membroSelecionado.getNome());
                                                System.out.println("Exemplar: " + exemplarDisponivel.getCodigoPatrimonio());
                                                System.out.println("Prazo máximo para devolução: 14 dias");
                                                System.out.println("------------------------------------");
                                            }

                                        } else {
                                            System.out.println("Não existem exemplares disponíveis para este título.");
                                            System.out.print("Deseja fazer uma reserva? (S/N): ");
                                            String opcaoReserva = sc.nextLine();

                                            if (opcaoReserva.equalsIgnoreCase("S")) {
                                                biblioteca.realizarReserva(livroSelecionado, membroSelecionado);
                                            } else {
                                                System.out.println("Você optou por não fazer reserva.");
                                            }
                                        }

                                    } else {
                                        System.out.println("Usuário não encontrado no cadastro.");
                                    }

                                } else {
                                    System.out.println("Título não encontrado no acervo.");
                                }
                                break;
                            }

                            case 3: {
                                System.out.println("Você escolheu - Realizar devolução");
                                System.out.println("-------------------------------------------");

                                System.out.print("Informe o título do livro a ser devolvido: ");
                                String tituloDevolucao = sc.nextLine();

                                System.out.print("Informe a matrícula do usuário: ");
                                String matricula = sc.nextLine();

                                Livro livroDevolucao = null;

                                // LOCALIZAR LIVRO
                                for (Livro livro : biblioteca.consultarAcervo()) {
                                    if (livro.getTitulo().equalsIgnoreCase(tituloDevolucao)) {
                                        livroDevolucao = livro;
                                        break;
                                    }
                                }

                                if (livroDevolucao != null) {

                                    boolean emprestimoEncontrado = false;

                                    // LOCALIZAR EMPRÉSTIMO ATIVO DO MEMBRO
                                    for (Exemplar exemplar : livroDevolucao.getExemplares()) {

                                        Emprestimo emprestimo =
                                                biblioteca.localizarEmprestimoAtivo(exemplar);

                                        if (emprestimo != null &&
                                                emprestimo.getMembro().getMatricula().equals(matricula)) {

                                            biblioteca.realizarDevolucao(
                                                    exemplar,
                                                    LocalDateTime.now()
                                            );

                                            System.out.println("Devolução realizada com sucesso!");
                                            System.out.println("Livro: " + livroDevolucao.getTitulo());
                                            System.out.println("Usuário: " + emprestimo.getMembro().getNome());
                                            System.out.println("-------------------------------------------");

                                            emprestimoEncontrado = true;
                                            break;
                                        }
                                    }

                                    if (!emprestimoEncontrado) {
                                        System.out.println("Nenhum empréstimo ativo encontrado para este usuário e livro.");
                                    }

                                } else {
                                    System.out.println("Livro não encontrado no acervo.");
                                }

                                break;
                            }

                            case 4: {                   // NA NOVA IMPLEMENTAÇÃO OOP NÃO É NECESSÁRIO CALCULAR MULTA ENTAO O CASE 4 AGORA SERVE PARA CONSULTAR MULTA
                                System.out.println("Você escolheu - Consultar multas");
                                System.out.println("-------------------------------------------");

                                List<Multa> multas = biblioteca.consultarMultas();

                                if (multas.isEmpty()) {
                                    System.out.println("Não existem multas registradas.");
                                } else {
                                    for (Multa multa : multas) {
                                        System.out.println("Membro: " +
                                                multa.getEmprestimo().getMembro().getNome());

                                        System.out.println("Valor: R$ " + multa.getValorTotal());
                                        System.out.println("Dias de atraso: " + multa.getDiasAtraso());
                                        if (multa.getSituacaoMulta()) {
                                            System.out.println("Situação: Paga");
                                        } else {
                                            System.out.println("Situação: Pendente");
                                        }
                                        System.out.println("-------------------------------------------");
                                    }
                                }

                                break;
                            }

                            case 5: {
                                System.out.println("Você escolheu - Cadastrar Livro");
                                System.out.println("------------------------------------");

                                System.out.print("Informe o título do livro: ");
                                String titulo = sc.nextLine();

                                System.out.print("Informe o autor do livro: ");
                                String autor = sc.nextLine();

                                System.out.print("Informe o ISBN do livro: ");
                                String isbn = sc.nextLine();

                                Livro livroCadastro = null;

                                // VERIFICAR SE O LIVRO JÁ ESTÁ CADASTRADO
                                for (Livro livro : biblioteca.consultarAcervo()) {
                                    if (livro.getISBN().equals(isbn)) {
                                        livroCadastro = livro;
                                        break;
                                    }
                                }

                                if (livroCadastro != null) {
                                    System.out.println("O livro já está cadastrado.");

                                    System.out.print("Deseja adicionar exemplares? (S/N): ");
                                    String escolhaRegistro = sc.nextLine();

                                    if (escolhaRegistro.equalsIgnoreCase("S")) {
                                        System.out.print("Quantos exemplares deseja adicionar? ");
                                        int quantidade = Integer.parseInt(sc.nextLine());

                                        if (quantidade > 0) {

                                            for (int i = 1; i <= quantidade; i++) {
                                                System.out.print("Informe o código de patrimônio do exemplar " + i + ": ");
                                                String codigoPatrimonio = sc.nextLine();

                                                System.out.print("Informe o estado de conservação do exemplar " + i + ": ");
                                                String estadoConservacao = sc.nextLine();

                                                Exemplar novoExemplar = new Exemplar(
                                                        codigoPatrimonio,
                                                        estadoConservacao
                                                );

                                                biblioteca.cadastrarExemplar(livroCadastro, novoExemplar);
                                            }

                                            System.out.println("Exemplares adicionados com sucesso!");

                                        } else {
                                            System.out.println("A quantidade deve ser maior que zero.");
                                        }

                                    } else {
                                        System.out.println("Você optou por não adicionar exemplares.");
                                    }

                                } else {
                                    System.out.print("Informe a quantidade de exemplares: ");
                                    int quantidade = Integer.parseInt(sc.nextLine());

                                    if (quantidade > 0) {

                                        livroCadastro = new Livro(titulo, autor, isbn);
                                        biblioteca.cadastrarLivro(livroCadastro);

                                        for (int i = 1; i <= quantidade; i++) {
                                            System.out.print("Informe o código de patrimônio do exemplar " + i + ": ");
                                            String codigoPatrimonio = sc.nextLine();

                                            System.out.print("Informe o estado de conservação do exemplar " + i + ": ");
                                            String estadoConservacao = sc.nextLine();

                                            Exemplar novoExemplar = new Exemplar(
                                                    codigoPatrimonio,
                                                    estadoConservacao
                                            );

                                            biblioteca.cadastrarExemplar(livroCadastro, novoExemplar);
                                        }

                                        System.out.println("Livro cadastrado com sucesso!");

                                    } else {
                                        System.out.println("A quantidade deve ser maior que zero. Cadastro não realizado.");
                                    }
                                }

                                System.out.println("------------------------------------");
                                break;
                            }

                            case 6: {
                                System.out.println("Você escolheu - Cadastrar Usuário");
                                System.out.println("-------------------------------------------");

                                System.out.print("Informe a matrícula do usuário para cadastro: ");
                                String matricula = sc.nextLine();

                                Membro membroEncontrado = null;

                                for (Membro membro : biblioteca.consultarMembros()) {
                                    if (membro.getMatricula().equals(matricula)) {
                                        membroEncontrado = membro;
                                        break;
                                    }
                                }

                                if (membroEncontrado != null) {
                                    System.out.println("O usuário " + membroEncontrado.getNome()
                                            + " já está cadastrado.");
                                } else {
                                    System.out.print("Informe o nome do usuário para cadastro: ");
                                    String nome = sc.nextLine();

                                    System.out.print("Informe se o usuário é aluno, professor ou funcionario: ");
                                    String tipo = sc.nextLine();

                                    Membro novoMembro = null;

                                    if (tipo.equalsIgnoreCase("aluno")) {
                                        novoMembro = new Aluno(nome, matricula);
                                    } else if (tipo.equalsIgnoreCase("professor")) {
                                        novoMembro = new Professor(nome, matricula);
                                    } else if (tipo.equalsIgnoreCase("funcionario")) {
                                        novoMembro = new Funcionario(nome, matricula);
                                    }

                                    if (novoMembro != null) {
                                        biblioteca.cadastrarMembro(novoMembro);

                                        System.out.println("-------------------------------------------");
                                        System.out.println("NOVO MEMBRO CADASTRADO");
                                        System.out.println("Nome: " + novoMembro.getNome());
                                        System.out.println("Matrícula: " + novoMembro.getMatricula());
                                        System.out.println("Tipo: " + tipo);
                                        System.out.println("-------------------------------------------");
                                    } else {
                                        System.out.println("Tipo de usuário inválido. Cadastro não realizado.");
                                    }
                                }

                                break;
                            }
                            case 7: {
                                System.out.println("Você escolheu - Consultar reservas");
                                System.out.println("-------------------------------------------");

                                List<Reserva> reservas = biblioteca.consultarReservas();

                                if (reservas.isEmpty()) {
                                    System.out.println("Não existem reservas registradas.");
                                } else {
                                    for (Reserva reserva : reservas) {
                                        System.out.println("Livro: " + reserva.getLivro().getTitulo());
                                        System.out.println("Membro: " + reserva.getMembro().getNome());
                                        System.out.println("Matrícula: " + reserva.getMembro().getMatricula());
                                        System.out.println("-------------------------------------------");
                                    }
                                }

                                break;
                            }

                            case 8: {
                                System.out.println("Você escolheu - Consultar situação do membro");
                                System.out.println("-------------------------------------------");

                                System.out.print("Informe a matrícula do membro: ");
                                String matricula = sc.nextLine();

                                Membro membroSelecionado = null;

                                for (Membro membro : biblioteca.consultarMembros()) {
                                    if (membro.getMatricula().equals(matricula)) {
                                        membroSelecionado = membro;
                                        break;
                                    }
                                }

                                if (membroSelecionado != null) {

                                    System.out.println("-------------------------------------------");
                                    System.out.println("*** DADOS DO MEMBRO ***");
                                    System.out.println("Nome: " + membroSelecionado.getNome());
                                    System.out.println("Matrícula: " + membroSelecionado.getMatricula());

                                    // CONSULTAR EMPRÉSTIMOS ATIVOS
                                    int emprestimosAtivos =
                                            biblioteca.contarEmprestimosAtivos(membroSelecionado);

                                    System.out.println("Empréstimos ativos: " + emprestimosAtivos);

                                    // CONSULTAR MULTAS
                                    List<Multa> multas =
                                            biblioteca.consultarMultasMembro(membroSelecionado);

                                    System.out.println("-------------------------------------------");
                                    System.out.println("*** MULTAS ***");

                                    if (multas.isEmpty()) {
                                        System.out.println("O membro não possui multas registradas.");
                                    } else {
                                        for (Multa multa : multas) {
                                            System.out.println("Valor: R$ " + multa.getValorTotal());
                                            System.out.println("Dias de atraso: " + multa.getDiasAtraso());

                                            if (multa.getSituacaoMulta()) {
                                                System.out.println("Situação: Paga");
                                            } else {
                                                System.out.println("Situação: Pendente");
                                            }

                                            System.out.println("-------------------------------------------");
                                        }
                                    }

                                    // CONSULTAR RESERVAS
                                    List<Reserva> reservas =
                                            biblioteca.consultarReservasMembro(membroSelecionado);

                                    System.out.println("*** RESERVAS ***");

                                    if (reservas.isEmpty()) {
                                        System.out.println("O membro não possui reservas registradas.");
                                    } else {
                                        for (Reserva reserva : reservas) {
                                            System.out.println("Livro: " + reserva.getLivro().getTitulo());
                                            System.out.println("-------------------------------------------");
                                        }
                                    }

                                } else {
                                    System.out.println("Membro não encontrado no cadastro.");
                                }

                                break;
                            }

                            case 9: {
                                System.out.println("Você escolheu - Registrar pagamento de multa");
                                System.out.println("-------------------------------------------");

                                System.out.print("Informe a matrícula do membro: ");
                                String matricula = sc.nextLine();

                                Membro membroSelecionado = null;

                                for (Membro membro : biblioteca.consultarMembros()) {
                                    if (membro.getMatricula().equals(matricula)) {
                                        membroSelecionado = membro;
                                        break;
                                    }
                                }

                                if (membroSelecionado != null) {

                                    List<Multa> multasPendentes =
                                            biblioteca.consultarMultasPendentes(membroSelecionado);

                                    if (multasPendentes.isEmpty()) {
                                        System.out.println("O membro não possui multas pendentes.");
                                    } else {
                                        System.out.println("Multas pendentes de "
                                                + membroSelecionado.getNome() + ":");

                                        for (int i = 0; i < multasPendentes.size(); i++) {
                                            Multa multa = multasPendentes.get(i);

                                            System.out.println("-------------------------------------------");
                                            System.out.println("Opção: " + (i + 1));
                                            System.out.println("Valor: R$ " + multa.getValorTotal());
                                            System.out.println("Dias de atraso: " + multa.getDiasAtraso());
                                        }

                                        System.out.println("-------------------------------------------");
                                        System.out.print("Informe o número da multa que deseja pagar: ");
                                        int opcaoMulta = Integer.parseInt(sc.nextLine());

                                        if (opcaoMulta >= 1 && opcaoMulta <= multasPendentes.size()) {

                                            Multa multaSelecionada = multasPendentes.get(opcaoMulta - 1);

                                            biblioteca.registrarPagamentoMulta(
                                                    membroSelecionado,
                                                    multaSelecionada
                                            );

                                        } else {
                                            System.out.println("Opção de multa inválida.");
                                        }
                                    }

                                } else {
                                    System.out.println("Membro não encontrado no cadastro.");
                                }

                                break;
                            }

                            case 10: {
                                System.out.println("Você escolheu - Cancelar reserva");
                                System.out.println("-------------------------------------------");

                                System.out.print("Informe a matrícula do membro: ");
                                String matricula = sc.nextLine();

                                Membro membroSelecionado = null;

                                for (Membro membro : biblioteca.consultarMembros()) {
                                    if (membro.getMatricula().equals(matricula)) {
                                        membroSelecionado = membro;
                                        break;
                                    }
                                }

                                if (membroSelecionado != null) {

                                    List<Reserva> reservas =
                                            biblioteca.consultarReservasMembro(membroSelecionado);

                                    if (reservas.isEmpty()) {
                                        System.out.println("O membro não possui reservas registradas.");
                                    } else {

                                        System.out.println("Reservas de " + membroSelecionado.getNome() + ":");

                                        for (int i = 0; i < reservas.size(); i++) {
                                            System.out.println("-------------------------------------------");
                                            System.out.println("Opção: " + (i + 1));
                                            System.out.println("Livro: " + reservas.get(i).getLivro().getTitulo());
                                        }

                                        System.out.println("-------------------------------------------");
                                        System.out.print("Informe o número da reserva que deseja cancelar: ");
                                        int opcaoReserva = Integer.parseInt(sc.nextLine());

                                        if (opcaoReserva >= 1 && opcaoReserva <= reservas.size()) {

                                            Reserva reservaSelecionada = reservas.get(opcaoReserva - 1);

                                            biblioteca.cancelarReserva(
                                                    membroSelecionado,
                                                    reservaSelecionada
                                            );

                                        } else {
                                            System.out.println("Opção de reserva inválida.");
                                        }
                                    }

                                } else {
                                    System.out.println("Membro não encontrado no cadastro.");
                                }

                                break;
                            }

                            case 11:
                                System.out.println("Fazendo logout");
                                break;
                            default:
                                System.out.println("Opção inválida");
                        }
                    } break;
                } else if (tentativa_senha.equals("SAIR")) {
                    break;
                } else {
                    System.out.println("Senha INVÁLIDA - " + tentativas_restantes + " tentativas restantes ");
                    tentativas++;
                }
            }

        } else if (escolha == 2) {
            while (true) {
                System.out.println("Você logou como USUÁRIO");
                System.out.println("Selecione uma opção: ");
                System.out.println("1- Consultar acervo");
                System.out.println("2- Logout");
                int opcaoUsuario = sc.nextInt();
                sc.nextLine();

                if (opcaoUsuario == 1) {
                    System.out.println("Você escolheu - Consultar acervo");
                    System.out.println("------------------------------------");
                    System.out.print("Digite o título do livro a ser buscado: ");
                    String busca = sc.nextLine();

                    Livro livroEncontrado = null;

                    for (Livro livro : biblioteca.consultarAcervo()) {
                        if (livro.getTitulo().equalsIgnoreCase(busca)) {
                            livroEncontrado = livro;
                            break;
                        }
                    }

                    if (livroEncontrado != null) {
                        int qtdExemplaresDisponiveis = 0;

                        for (Exemplar exemplar : livroEncontrado.getExemplares()) {
                            if (!exemplar.getEmprestado()) {
                                qtdExemplaresDisponiveis++;
                            }
                        }

                        System.out.println("------------------------------------");
                        System.out.println("*** RESULTADO ***");
                        System.out.println("Título: " + livroEncontrado.getTitulo());
                        System.out.println("Autor: " + livroEncontrado.getAutor());
                        System.out.println("Quantidade de exemplares disponíveis: "
                                + qtdExemplaresDisponiveis);
                        System.out.println("------------------------------------");

                        if (qtdExemplaresDisponiveis > 0) {
                            System.out.println("Livro está disponível, solicite ao bibliotecário um exemplar.\n");
                        } else {
                            System.out.println("Não existem exemplares disponíveis, solicite ao bibliotecário para fazer a reserva.\n");
                        }
                    } else {
                        System.out.println("O livro " + busca
                                + " não está disponível em nossa biblioteca.\n");
                    }
                } else if (opcaoUsuario == 2) {
                    break;
                } else {
                    System.out.println("Opção inválida!\n");
                }
            }
        } else if (escolha == 3) {
            break;
        } else {
            System.out.println("Escolha inválida.\n");
        }
    } while (true);

    System.out.println("PROGRAMA ENCERRADO");
}