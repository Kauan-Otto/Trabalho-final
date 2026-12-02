package modelo;

import java.time.LocalDateTime;

public record RegistroAcesso(LocalDateTime dataHora, Agente agente, Operacao operacao,
                             Restrito recurso, boolean liberado) {

    public String paraLinha() {
        String momento = String.format("%02d/%02d/%d %02d:%02d:%02d",
                dataHora.getDayOfMonth(), dataHora.getMonthValue(), dataHora.getYear(),
                dataHora.getHour(), dataHora.getMinute(), dataHora.getSecond());
        String resultado = "NEGADO";
        if (liberado) {
            resultado = "LIBERADO";
        }
        return "[" + momento + "] " + resultado + " | " + operacao
                + " | agente " + agente.getMatricula() + " " + agente.getNome()
                + " | " + recurso.getDescricao();
    }
}
