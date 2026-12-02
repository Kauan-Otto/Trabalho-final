package persistencia;

import modelo.NivelAutorizacao;
import modelo.Setor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioSetores extends RepositorioCsv {

    public RepositorioSetores(String caminho) {
        super(caminho);
    }

    public List<Setor> carregar() throws IOException {
        List<Setor> setores = new ArrayList<>();
        for (String linha : lerLinhas()) {
            if (!linha.isBlank()) {
                String[] campos = linha.split(";");
                String codigo = campos[0];
                String nome = campos[1];
                NivelAutorizacao nivelExigido = NivelAutorizacao.valueOf(campos[2]);
                setores.add(new Setor(codigo, nome, nivelExigido));
            }
        }
        return setores;
    }

    public void salvar(List<Setor> setores) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Setor setor : setores) {
            linhas.add(setor.paraCsv());
        }
        gravarLinhas(linhas);
    }
}
