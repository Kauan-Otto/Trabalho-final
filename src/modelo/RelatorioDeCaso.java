package modelo;

public class RelatorioDeCaso extends Documento {
    private String objeto;
    private String procedimento;

    public RelatorioDeCaso(int protocolo, String titulo, NivelAutorizacao nivel, Setor setor,
                           String objeto, String procedimento) {
        super(protocolo, titulo, nivel, setor);
        this.objeto = objeto;
        this.procedimento = procedimento;
    }

    @Override
    public String getTipo() {
        return "Relatório de caso";
    }

    @Override
    protected String marcador() {
        return "RELATORIO";
    }

    @Override
    protected String conteudoIntegral() {
        return montar(objeto, procedimento);
    }

    @Override
    protected String conteudoTarjado() {
        return montar(tarjar(objeto), tarjar(procedimento));
    }

    @Override
    protected String conteudoCsv() {
        return objeto + ";" + procedimento;
    }

    @Override
    protected void destruirConteudo() {
        objeto = tarjar(objeto);
        procedimento = tarjar(procedimento);
    }

    private String montar(String textoObjeto, String textoProcedimento) {
        return "Objeto: " + textoObjeto + "\nProcedimento de contenção: " + textoProcedimento;
    }
}
