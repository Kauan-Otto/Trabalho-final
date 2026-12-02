package persistencia;

import modelo.Agente;
import modelo.NivelAutorizacao;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioAgentes extends RepositorioCsv {

    public RepositorioAgentes(String caminho) {
        super(caminho);
    }

    public List<Agente> carregar() throws IOException {
        List<Agente> agentes = new ArrayList<>();
        for (String linha : lerLinhas()) {
            if (!linha.isBlank()) {
                String[] campos = linha.split(";");
                int matricula = Integer.parseInt(campos[0]);
                String nome = campos[1];
                NivelAutorizacao nivel = NivelAutorizacao.valueOf(campos[2]);
                agentes.add(new Agente(matricula, nome, nivel));
            }
        }
        return agentes;
    }

    public void salvar(List<Agente> agentes) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Agente agente : agentes) {
            linhas.add(agente.paraCsv());
        }
        gravarLinhas(linhas);
    }
}
