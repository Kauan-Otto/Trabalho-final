package servico;

import modelo.Agente;
import modelo.Documento;
import modelo.Memorando;
import modelo.NivelAutorizacao;
import modelo.Operacao;
import modelo.RegistroAcesso;
import modelo.RelatorioDeCaso;
import modelo.Restrito;
import modelo.Setor;
import persistencia.Auditoria;
import persistencia.RepositorioAgentes;
import persistencia.RepositorioDocumentos;
import persistencia.RepositorioSetores;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Departamento {
    private final Map<Integer, Agente> agentes = new TreeMap<>();
    private final Map<String, Setor> setores = new TreeMap<>();
    private final Map<Integer, Documento> documentos = new TreeMap<>();

    private final RepositorioAgentes repositorioAgentes;
    private final RepositorioSetores repositorioSetores;
    private final RepositorioDocumentos repositorioDocumentos;
    private final Auditoria auditoria;

    public Departamento(String pastaDados) throws IOException {
        repositorioAgentes = new RepositorioAgentes(pastaDados + "/agentes.csv");
        repositorioSetores = new RepositorioSetores(pastaDados + "/setores.csv");
        repositorioDocumentos = new RepositorioDocumentos(pastaDados + "/documentos.csv");
        auditoria = new Auditoria(pastaDados + "/auditoria.txt");

        for (Agente agente : repositorioAgentes.carregar()) {
            agentes.put(agente.getMatricula(), agente);
        }
        for (Setor setor : repositorioSetores.carregar()) {
            setores.put(setor.getCodigo(), setor);
        }
        for (Documento documento : repositorioDocumentos.carregar(setores)) {
            documentos.put(documento.getProtocolo(), documento);
        }
    }

    public Agente cadastrarAgente(int matricula, String nome, NivelAutorizacao nivel) throws IOException {
        if (matricula <= 0 || agentes.containsKey(matricula)) {
            return null;
        }
        Agente agente = new Agente(matricula, nome, nivel);
        agentes.put(matricula, agente);
        repositorioAgentes.salvar(listarAgentes());
        return agente;
    }

    public Agente buscarAgente(int matricula) {
        return agentes.get(matricula);
    }

    public List<Agente> listarAgentes() {
        List<Agente> lista = new ArrayList<>();
        for (Agente agente : agentes.values()) {
            lista.add(agente);
        }
        return lista;
    }

    public void alterarNivel(Agente agente, NivelAutorizacao nivel) throws IOException {
        agente.setNivel(nivel);
        repositorioAgentes.salvar(listarAgentes());
    }

    public void desligarAgente(Agente agente) throws IOException {
        agentes.remove(agente.getMatricula());
        repositorioAgentes.salvar(listarAgentes());
    }

    public Setor cadastrarSetor(String codigo, String nome, NivelAutorizacao nivelExigido) throws IOException {
        Setor setor = new Setor(codigo, nome, nivelExigido);
        if (setores.containsKey(setor.getCodigo())) {
            return null;
        }
        setores.put(setor.getCodigo(), setor);
        repositorioSetores.salvar(listarSetores());
        return setor;
    }

    public Setor buscarSetor(String codigo) {
        return setores.get(codigo.toUpperCase());
    }

    public List<Setor> listarSetores() {
        List<Setor> lista = new ArrayList<>();
        for (Setor setor : setores.values()) {
            lista.add(setor);
        }
        return lista;
    }

    public boolean solicitarEntrada(Agente agente, Setor setor) throws IOException {
        return autorizar(agente, Operacao.ENTRADA, setor);
    }

    public Documento arquivarMemorando(String titulo, NivelAutorizacao nivel, Setor setor,
                                       String remetente, String destinatario, String mensagem)
            throws IOException {
        Documento memorando = new Memorando(proximoProtocolo(), titulo, nivel, setor,
                remetente, destinatario, mensagem);
        arquivar(memorando);
        return memorando;
    }

    public Documento arquivarRelatorio(String titulo, NivelAutorizacao nivel, Setor setor,
                                       String objeto, String procedimento) throws IOException {
        Documento relatorio = new RelatorioDeCaso(proximoProtocolo(), titulo, nivel, setor,
                objeto, procedimento);
        arquivar(relatorio);
        return relatorio;
    }

    public Documento buscarDocumento(int protocolo) {
        return documentos.get(protocolo);
    }

    public List<Documento> listarDocumentos() {
        List<Documento> lista = new ArrayList<>();
        for (Documento documento : documentos.values()) {
            lista.add(documento);
        }
        return lista;
    }

    public String consultarDocumento(Agente agente, Documento documento) throws IOException {
        autorizar(agente, Operacao.LEITURA, documento);
        return documento.lerComo(agente);
    }

    public boolean expurgarDocumento(Agente agente, Documento documento) throws IOException {
        if (documento.isExpurgado()) {
            return false;
        }
        boolean liberado = autorizar(agente, Operacao.EXPURGO, documento);
        if (liberado) {
            documento.expurgar();
            repositorioDocumentos.salvar(listarDocumentos());
        }
        return liberado;
    }

    public List<String> historico() throws IOException {
        return auditoria.historico();
    }

    public List<String> historicoDoAgente(int matricula) throws IOException {
        return auditoria.historicoDoAgente(matricula);
    }

    private void arquivar(Documento documento) throws IOException {
        documentos.put(documento.getProtocolo(), documento);
        repositorioDocumentos.salvar(listarDocumentos());
    }

    private int proximoProtocolo() {
        int maior = 0;
        for (int protocolo : documentos.keySet()) {
            if (protocolo > maior) {
                maior = protocolo;
            }
        }
        return maior + 1;
    }

    private boolean autorizar(Agente agente, Operacao operacao, Restrito recurso) throws IOException {
        boolean liberado = recurso.permiteAcesso(agente);
        auditoria.registrar(new RegistroAcesso(LocalDateTime.now(), agente, operacao, recurso, liberado));
        return liberado;
    }
}
