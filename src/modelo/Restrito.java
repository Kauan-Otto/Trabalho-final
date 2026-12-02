package modelo;

public interface Restrito {
    boolean permiteAcesso(Agente agente);

    String getDescricao();
}
