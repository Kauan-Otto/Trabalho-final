package modelo;

public class Agente {
    private final int matricula;
    private final String nome;
    private NivelAutorizacao nivel;

    public Agente(int matricula, String nome, NivelAutorizacao nivel) {
        this.matricula = matricula;
        this.nome = nome;
        this.nivel = nivel;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public NivelAutorizacao getNivel() {
        return nivel;
    }

    public void setNivel(NivelAutorizacao nivel) {
        this.nivel = nivel;
    }

    public boolean possuiNivel(NivelAutorizacao exigido) {
        return nivel.atende(exigido);
    }

    public String paraCsv() {
        return matricula + ";" + nome + ";" + nivel;
    }

    @Override
    public String toString() {
        return matricula + " - " + nome + " | " + nivel.descricao();
    }
}
