package persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class RepositorioCsv {
    private final Path caminho;

    public RepositorioCsv(String caminho) {
        this.caminho = Paths.get(caminho);
    }

    protected List<String> lerLinhas() throws IOException {
        Files.writeString(caminho, "", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        return Files.readAllLines(caminho);
    }

    protected void gravarLinhas(List<String> linhas) throws IOException {
        Files.write(caminho, linhas);
    }
}
