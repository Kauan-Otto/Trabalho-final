import servico.Departamento;
import terminal.Terminal;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Departamento departamento = new Departamento("dados");
        Terminal terminal = new Terminal(departamento);
        terminal.iniciar();
    }
}
