package persistencia;

import modelo.Documento;
import modelo.Memorando;
import modelo.NivelAutorizacao;
import modelo.RelatorioDeCaso;
import modelo.Setor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RepositorioDocumentos extends RepositorioCsv {

    public RepositorioDocumentos(String caminho) {
        super(caminho);
    }

    public List<Documento> carregar(Map<String, Setor> setores) throws IOException {
        List<Documento> documentos = new ArrayList<>();
        for (String linha : lerLinhas()) {
            if (!linha.isBlank()) {
                String[] campos = linha.split(";");
                String marcador = campos[0];
                int protocolo = Integer.parseInt(campos[1]);
                String titulo = campos[2];
                NivelAutorizacao nivel = NivelAutorizacao.valueOf(campos[3]);
                Setor setor = setores.get(campos[4]);
                boolean expurgado = campos[5].equals("true");

                Documento documento;
                if (marcador.equals("MEMORANDO")) {
                    documento = new Memorando(protocolo, titulo, nivel, setor, campos[6], campos[7], campos[8]);
                } else {
                    documento = new RelatorioDeCaso(protocolo, titulo, nivel, setor, campos[6], campos[7]);
                }
                if (expurgado) {
                    documento.expurgar();
                }
                documentos.add(documento);
            }
        }
        return documentos;
    }

    public void salvar(List<Documento> documentos) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Documento documento : documentos) {
            linhas.add(documento.paraCsv());
        }
        gravarLinhas(linhas);
    }
}
