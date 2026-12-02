package modelo;

public class Setor implements Restrito {
    private final String codigo;
    private final String nome;
    private final NivelAutorizacao nivelExigido;

    public Setor(String codigo, String nome, NivelAutorizacao nivelExigido) {
        this.codigo = codigo.toUpperCase();
        this.nome = nome;
        this.nivelExigido = nivelExigido;
    }

    public String getCodigo() {
        return codigo;
    }

    public NivelAutorizacao getNivelExigido() {
        return nivelExigido;
    }

    @Override
    public boolean permiteAcesso(Agente agente) {
        return agente.possuiNivel(nivelExigido);
    }

    @Override
    public String getDescricao() {
        return "Setor " + codigo + " - " + nome;
    }

    public String paraCsv() {
        return codigo + ";" + nome + ";" + nivelExigido;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome + " | exige " + nivelExigido.descricao();
    }
}
