
# Sistema Biblioteca – Gestão de Biblioteca Universitária

Projeto desenvolvido na trilha **Java (JDK 27)** no **IntelliJ IDEA Community Edition**, como parte do Projeto de Bloco.

## Evolução do Projeto

### TP1 – Implementação inicial

Desenvolvimento do protótipo inicial do sistema de gerenciamento de biblioteca, com levantamento de requisitos funcionais e não funcionais, casos de uso, diagrama UML e justificativa de escopo.

### TP2 – Implementação Orientada a Objetos

Evolução do protótipo inicial para uma implementação utilizando os conceitos de Programação Orientada a Objetos (POO).

Nesta etapa, o sistema passou a utilizar classes para representar as entidades da biblioteca, com aplicação de encapsulamento, abstração, herança e polimorfismo.

## Estrutura do Repositório

- `docs/`: documentação do projeto, diagramas UML atualizados e relatório de rastreabilidade modelo-código.
- `src/`: código-fonte da implementação orientada a objetos.

### Organização do código-fonte

- `modelo/`: classes Livro, Exemplar, Membro, Aluno, Professor, Funcionario, Emprestimo, Reserva e Multa.
- `servico/`: classe Biblioteca, responsável pelas operações e regras de negócio.
- `Main.java`: classe principal, responsável pela interação com o usuário.
- `Testes.java`: classe utilizada para executar os cenários de teste.

## Funcionalidades

- Cadastro de livros, exemplares e membros.
- Consulta do acervo e disponibilidade.
- Realização de empréstimos e devoluções.
- Controle de prazos de devolução.
- Cálculo e registro de multas.
- Consulta e pagamento de multas.
- Realização, consulta e cancelamento de reservas.
- Consulta da situação dos membros.
- Aplicação de regras de negócio, como limite de empréstimos e bloqueio por multas pendentes.

## Conceitos de Orientação a Objetos

- **Encapsulamento:** proteção dos atributos por meio de modificadores de acesso e métodos.
- **Abstração:** representação de conceitos do domínio por meio de classes.
- **Herança:** especialização da classe Membro em Aluno, Professor e Funcionario.
- **Polimorfismo:** utilização de diferentes tipos de membros por meio da classe base.

## Como Executar

1. Certifique-se de ter o JDK 27 instalado.
2. Abra a pasta `SistemaBiblioteca` no IntelliJ IDEA.
3. Aguarde a configuração do projeto.
4. Execute a classe `Main.java` para iniciar o sistema.
5. Para executar os cenários de teste, execute a classe `Testes.java`.

## Documentação

Os diagramas UML e o relatório de rastreabilidade modelo-código estão disponíveis na pasta `docs/`.
