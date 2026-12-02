package modelo;

public abstract class Documento implements Restrito {
    private final int protocolo;
    private final String titulo;
    private final NivelAutorizacao nivel;
    private final Setor setor;
    private boolean expurgado;

    public Documento(int protocolo, String titulo, NivelAutorizacao nivel, Setor setor) {
        this.protocolo = protocolo;
        this.titulo = titulo;
        this.nivel = nivel;
        this.setor = setor;
        this.expurgado = false;
    }

    public abstract String getTipo();

    protected abstract String marcador();

    protected abstract String conteudoIntegral();

    protected abstract String conteudoTarjado();

    protected abstract String conteudoCsv();

    protected abstract void destruirConteudo();

    public int getProtocolo() {
        return protocolo;
    }

    public NivelAutorizacao getNivel() {
        return nivel;
    }

    public Setor getSetor() {
        return setor;
    }

    public boolean isExpurgado() {
        return expurgado;
    }

    @Override
    public boolean permiteAcesso(Agente agente) {
        return agente.possuiNivel(nivel) && setor.permiteAcesso(agente);
    }

    @Override
    public String getDescricao() {
        return getTipo() + " nº " + protocolo + " - " + titulo;
    }

    public String lerComo(Agente agente) {
        if (permiteAcesso(agente)) {
            return conteudoIntegral();
        }
        return conteudoTarjado();
    }

    public void expurgar() {
        destruirConteudo();
        expurgado = true;
    }

    protected String tarjar(String texto) {
        String tarjado = "";
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == ' ') {
                tarjado = tarjado + " ";
            } else {
                tarjado = tarjado + "█";
            }
        }
        return tarjado;
    }

    public String paraCsv() {
        return marcador() + ";" + protocolo + ";" + titulo + ";" + nivel + ";" + setor.getCodigo()
                + ";" + expurgado + ";" + conteudoCsv();
    }

    @Override
    public String toString() {
        String texto = "nº " + protocolo + " | " + getTipo() + " | " + titulo + " | " + nivel.descricao()
                + " | setor " + setor.getCodigo();
        if (expurgado) {
            texto = texto + " | EXPURGADO";
        }
        return texto;
    }
}
