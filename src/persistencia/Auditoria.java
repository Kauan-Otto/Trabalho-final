package persistencia;

import modelo.RegistroAcesso;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Auditoria {
    private final Path caminho;

    public Auditoria(String caminho) {
        this.caminho = Paths.get(caminho);
    }

    public void registrar(RegistroAcesso registro) throws IOException {
        Files.writeString(caminho, registro.paraLinha() + "\n",
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public List<String> historico() throws IOException {
        Files.writeString(caminho, "", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        return Files.readAllLines(caminho);
    }

    public List<String> historicoDoAgente(int matricula) throws IOException {
        String marca = "| agente " + matricula + " ";
        List<String> linhasDoAgente = new ArrayList<>();
        for (String linha : historico()) {
            if (linha.contains(marca)) {
                linhasDoAgente.add(linha);
            }
        }
        return linhasDoAgente;
    }
}
