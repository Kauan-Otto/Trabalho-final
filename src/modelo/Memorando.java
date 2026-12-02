package modelo;

public class Memorando extends Documento {
    private String remetente;
    private String destinatario;
    private String mensagem;

    public Memorando(int protocolo, String titulo, NivelAutorizacao nivel, Setor setor,
                     String remetente, String destinatario, String mensagem) {
        super(protocolo, titulo, nivel, setor);
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    @Override
    public String getTipo() {
        return "Memorando";
    }

    @Override
    protected String marcador() {
        return "MEMORANDO";
    }

    @Override
    protected String conteudoIntegral() {
        return montar(mensagem);
    }

    @Override
    protected String conteudoTarjado() {
        return montar(tarjar(mensagem));
    }

    @Override
    protected String conteudoCsv() {
        return remetente + ";" + destinatario + ";" + mensagem;
    }

    @Override
    protected void destruirConteudo() {
        remetente = tarjar(remetente);
        destinatario = tarjar(destinatario);
        mensagem = tarjar(mensagem);
    }

    private String montar(String corpo) {
        return "De: " + remetente + "\nPara: " + destinatario + "\n\n" + corpo;
    }
}
