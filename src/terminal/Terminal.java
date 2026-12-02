package terminal;

import modelo.Agente;
import modelo.Documento;
import modelo.NivelAutorizacao;
import modelo.Setor;
import servico.Departamento;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Terminal {
    private final Scanner entrada = new Scanner(System.in);
    private final Departamento departamento;
    private Agente credencial;

    public Terminal(Departamento departamento) {
        this.departamento = departamento;
    }

    public void iniciar() throws IOException {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Opção: ");
            System.out.println();
            executar(opcao);
            if (opcao != 0) {
                aguardar();
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println();
        borda();
        System.out.println(" ARCA - Arquivo e Registro de Controle de Acesso");
        System.out.println(" Departamento de Custódia e Controle");
        borda();
        if (credencial == null) {
            System.out.println(" Credencial ativa: nenhuma");
        } else {
            System.out.println(" Credencial ativa: " + credencial);
        }
        linha();
        System.out.println("CREDENCIAL");
        System.out.println("  1. Apresentar credencial");
        System.out.println("AGENTES");
        System.out.println("  2. Cadastrar agente");
        System.out.println("  3. Listar agentes");
        System.out.println("  4. Alterar nível de autorização");
        System.out.println("  5. Desligar agente");
        System.out.println("SETORES");
        System.out.println("  6. Cadastrar setor");
        System.out.println("  7. Listar setores");
        System.out.println("  8. Solicitar entrada em setor");
        System.out.println("ARQUIVO");
        System.out.println("  9. Arquivar memorando");
        System.out.println(" 10. Arquivar relatório de caso");
        System.out.println(" 11. Listar acervo");
        System.out.println(" 12. Consultar documento");
        System.out.println(" 13. Expurgar documento");
        System.out.println("AUDITORIA");
        System.out.println(" 14. Histórico completo");
        System.out.println(" 15. Histórico de um agente");
        System.out.println();
        System.out.println("  0. Sair");
        linha();
    }

    private void executar(int opcao) throws IOException {
        switch (opcao) {
            case 1:
                apresentarCredencial();
                break;
            case 2:
                cadastrarAgente();
                break;
            case 3:
                listarAgentes();
                break;
            case 4:
                alterarNivel();
                break;
            case 5:
                desligarAgente();
                break;
            case 6:
                cadastrarSetor();
                break;
            case 7:
                listarSetores();
                break;
            case 8:
                solicitarEntrada();
                break;
            case 9:
                arquivarMemorando();
                break;
            case 10:
                arquivarRelatorio();
                break;
            case 11:
                listarAcervo();
                break;
            case 12:
                consultarDocumento();
                break;
            case 13:
                expurgarDocumento();
                break;
            case 14:
                exibirLinhas("Histórico de acessos", departamento.historico());
                break;
            case 15:
                historicoDoAgente();
                break;
            case 0:
                System.out.println("Terminal encerrado.");
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    private void apresentarCredencial() {
        int matricula = lerInteiro("Matrícula: ");
        Agente agente = departamento.buscarAgente(matricula);
        if (agente == null) {
            recusar("Não há agente com a matrícula " + matricula + ".");
            return;
        }
        credencial = agente;
        System.out.println("Credencial aceita: " + credencial);
    }

    private void cadastrarAgente() throws IOException {
        int matricula = lerInteiro("Matrícula: ");
        String nome = lerTexto("Nome: ");
        NivelAutorizacao nivel = lerNivel("Nível de autorização");
        if (departamento.buscarAgente(matricula) != null) {
            recusar("Já existe um agente com a matrícula " + matricula + ".");
            return;
        }
        if (matricula <= 0) {
            recusar("A matrícula deve ser um número positivo.");
            return;
        }
        Agente agente = departamento.cadastrarAgente(matricula, nome, nivel);
        System.out.println("Agente cadastrado: " + agente);
    }

    private void listarAgentes() {
        List<Agente> agentes = departamento.listarAgentes();
        cabecalho("Agentes", agentes.size());
        for (Agente agente : agentes) {
            System.out.println(agente);
        }
    }

    private void alterarNivel() throws IOException {
        int matricula = lerInteiro("Matrícula do agente: ");
        Agente agente = departamento.buscarAgente(matricula);
        if (agente == null) {
            recusar("Não há agente com a matrícula " + matricula + ".");
            return;
        }
        System.out.println("Nível atual: " + agente.getNivel().descricao());
        NivelAutorizacao nivel = lerNivel("Novo nível");
        departamento.alterarNivel(agente, nivel);
        System.out.println("Nível atualizado: " + agente);
    }

    private void desligarAgente() throws IOException {
        int matricula = lerInteiro("Matrícula do agente: ");
        Agente agente = departamento.buscarAgente(matricula);
        if (agente == null) {
            recusar("Não há agente com a matrícula " + matricula + ".");
            return;
        }
        if (!confirmar("Desligar " + agente.getNome() + "?")) {
            System.out.println("Desligamento cancelado.");
            return;
        }
        departamento.desligarAgente(agente);
        if (agente == credencial) {
            credencial = null;
        }
        System.out.println("Agente desligado: " + agente.getNome());
    }

    private void cadastrarSetor() throws IOException {
        String codigo = lerTexto("Código (sigla): ");
        String nome = lerTexto("Nome: ");
        NivelAutorizacao nivel = lerNivel("Nível exigido para entrar");
        Setor setor = departamento.cadastrarSetor(codigo, nome, nivel);
        if (setor == null) {
            recusar("Já existe um setor com o código " + codigo.toUpperCase() + ".");
            return;
        }
        System.out.println("Setor cadastrado: " + setor);
    }

    private void listarSetores() {
        List<Setor> setores = departamento.listarSetores();
        cabecalho("Setores", setores.size());
        for (Setor setor : setores) {
            System.out.println(setor);
        }
    }

    private void solicitarEntrada() throws IOException {
        if (credencial == null) {
            recusar("apresente uma credencial antes (opção 1).");
            return;
        }
        String codigo = lerTexto("Código do setor: ");
        Setor setor = departamento.buscarSetor(codigo);
        if (setor == null) {
            recusar("Não há setor com o código " + codigo + ".");
            return;
        }
        if (departamento.solicitarEntrada(credencial, setor)) {
            System.out.println("ENTRADA LIBERADA: " + setor.getDescricao());
        } else {
            System.out.println("ENTRADA NEGADA: " + setor.getDescricao() + " exige "
                    + setor.getNivelExigido().descricao() + "; a credencial apresentada é "
                    + credencial.getNivel().descricao() + ".");
        }
    }

    private void arquivarMemorando() throws IOException {
        String titulo = lerTexto("Título: ");
        NivelAutorizacao nivel = lerNivel("Classificação");
        String codigo = lerTexto("Setor de custódia (código): ");
        Setor setor = departamento.buscarSetor(codigo);
        if (setor == null) {
            recusar("Não há setor com o código " + codigo + ".");
            return;
        }
        String remetente = lerTexto("Remetente: ");
        String destinatario = lerTexto("Destinatário: ");
        String mensagem = lerTexto("Mensagem: ");
        Documento documento = departamento.arquivarMemorando(titulo, nivel, setor,
                remetente, destinatario, mensagem);
        System.out.println("Documento arquivado: " + documento);
    }

    private void arquivarRelatorio() throws IOException {
        String titulo = lerTexto("Título: ");
        NivelAutorizacao nivel = lerNivel("Classificação");
        String codigo = lerTexto("Setor de custódia (código): ");
        Setor setor = departamento.buscarSetor(codigo);
        if (setor == null) {
            recusar("Não há setor com o código " + codigo + ".");
            return;
        }
        String objeto = lerTexto("Objeto investigado: ");
        String procedimento = lerTexto("Procedimento de contenção: ");
        Documento documento = departamento.arquivarRelatorio(titulo, nivel, setor, objeto, procedimento);
        System.out.println("Documento arquivado: " + documento);
    }

    private void listarAcervo() {
        List<Documento> documentos = departamento.listarDocumentos();
        cabecalho("Acervo", documentos.size());
        for (Documento documento : documentos) {
            System.out.println(documento);
        }
    }

    private void consultarDocumento() throws IOException {
        if (credencial == null) {
            recusar("apresente uma credencial antes (opção 1).");
            return;
        }
        int protocolo = lerInteiro("Protocolo: ");
        Documento documento = departamento.buscarDocumento(protocolo);
        if (documento == null) {
            recusar("Não há documento com o protocolo " + protocolo + ".");
            return;
        }
        String conteudo = departamento.consultarDocumento(credencial, documento);

        linha();
        System.out.println(documento.getDescricao());
        System.out.println("Classificação: " + documento.getNivel().descricao());
        System.out.println("Custódia: " + documento.getSetor());
        linha();
        System.out.println(conteudo);
        linha();
        if (documento.isExpurgado()) {
            System.out.println("Documento expurgado: o conteúdo original foi destruído.");
        } else if (documento.permiteAcesso(credencial)) {
            System.out.println("Acesso integral concedido a " + credencial.getNome() + ".");
        } else {
            System.out.println("Acesso parcial: a credencial de " + credencial.getNome()
                    + " não cobre a classificação ou o setor de custódia.");
        }
    }

    private void expurgarDocumento() throws IOException {
        if (credencial == null) {
            recusar("apresente uma credencial antes (opção 1).");
            return;
        }
        int protocolo = lerInteiro("Protocolo: ");
        Documento documento = departamento.buscarDocumento(protocolo);
        if (documento == null) {
            recusar("Não há documento com o protocolo " + protocolo + ".");
            return;
        }
        if (!confirmar("Expurgar " + documento.getDescricao() + "? O conteúdo será destruído.")) {
            System.out.println("Expurgo cancelado.");
            return;
        }
        if (documento.isExpurgado()) {
            recusar("O documento nº " + documento.getProtocolo() + " já foi expurgado.");
            return;
        }
        if (departamento.expurgarDocumento(credencial, documento)) {
            System.out.println("EXPURGO EXECUTADO: " + documento.getDescricao());
        } else {
            System.out.println("EXPURGO NEGADO: só quem tem acesso integral ao documento pode expurgá-lo.");
        }
    }

    private void historicoDoAgente() throws IOException {
        int matricula = lerInteiro("Matrícula do agente: ");
        exibirLinhas("Histórico da matrícula " + matricula, departamento.historicoDoAgente(matricula));
    }

    private void exibirLinhas(String titulo, List<String> linhas) {
        cabecalho(titulo, linhas.size());
        for (String texto : linhas) {
            System.out.println(texto);
        }
    }

    private void cabecalho(String titulo, int quantidade) {
        System.out.println(titulo + " (" + quantidade + ")");
        linha();
        if (quantidade == 0) {
            System.out.println("Nenhum registro.");
        }
    }

    private void recusar(String motivo) {
        System.out.println("Operação recusada: " + motivo);
    }

    private void borda() {
        System.out.println("============================================================");
    }

    private void linha() {
        System.out.println("------------------------------------------------------------");
    }

    private boolean confirmar(String pergunta) {
        String resposta = lerTexto(pergunta + " (S/N): ");
        return resposta.toUpperCase().equals("S");
    }

    private void aguardar() {
        System.out.println();
        System.out.print("ENTER para voltar ao menu...");
        entrada.nextLine();
    }

    private int lerInteiro(String rotulo) {
        while (true) {
            System.out.print(rotulo);
            String texto = entrada.nextLine();
            if (ehInteiro(texto)) {
                return Integer.parseInt(texto);
            }
            System.out.println("Digite um número inteiro.");
        }
    }

    private boolean ehInteiro(String texto) {
        int inicio = 0;
        if (texto.length() > 1 && texto.charAt(0) == '-') {
            inicio = 1;
        }
        int digitos = texto.length() - inicio;
        if (digitos < 1 || digitos > 9) {
            return false;
        }
        for (int i = inicio; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (caractere < '0' || caractere > '9') {
                return false;
            }
        }
        return true;
    }

    private String lerTexto(String rotulo) {
        while (true) {
            System.out.print(rotulo);
            String texto = entrada.nextLine();
            if (!texto.isBlank()) {
                return texto.replace(";", ",");
            }
            System.out.println("Este campo é obrigatório.");
        }
    }

    private NivelAutorizacao lerNivel(String rotulo) {
        NivelAutorizacao[] niveis = NivelAutorizacao.values();
        for (NivelAutorizacao nivel : niveis) {
            System.out.println("   " + nivel.descricao());
        }
        while (true) {
            int grau = lerInteiro(rotulo + " (1 a " + niveis.length + "): ");
            for (NivelAutorizacao nivel : niveis) {
                if (nivel.getGrau() == grau) {
                    return nivel;
                }
            }
            System.out.println("Não existe nível de autorização " + grau + ".");
        }
    }
}
