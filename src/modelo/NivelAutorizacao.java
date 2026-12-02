package modelo;

public enum NivelAutorizacao {
    OSTENSIVO(1, "Ostensivo"),
    RESERVADO(2, "Reservado"),
    SECRETO(3, "Secreto"),
    ULTRASSECRETO(4, "Ultrassecreto"),
    DIRETORIA(5, "Diretoria");

    private final int grau;
    private final String rotulo;

    private NivelAutorizacao(int grau, String rotulo) {
        this.grau = grau;
        this.rotulo = rotulo;
    }

    public int getGrau() {
        return grau;
    }

    public boolean atende(NivelAutorizacao exigido) {
        return grau >= exigido.grau;
    }

    public String descricao() {
        return "Nível " + grau + " - " + rotulo;
    }
}
