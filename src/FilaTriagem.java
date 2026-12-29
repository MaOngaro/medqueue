import java.util.LinkedList;
import java.util.Queue;

public class FilaTriagem {
    private Queue<PacienteNormal> filaNormal;
    private Queue<PacientePrioritario> filaPrioritaria;

    public FilaTriagem() {
        this.filaNormal = new LinkedList<>();
        this.filaPrioritaria = new LinkedList<>();
    }

    public void addNormal(PacienteNormal paciente) {
        filaNormal.add(paciente);
    }
    public void addPrioritario(PacientePrioritario paciente) {
        filaPrioritaria.add(paciente);
    }
    public Pessoa chamarProximo() {
        if (!filaPrioritaria.isEmpty()) {
            return filaPrioritaria.poll();
        } else if (!filaNormal.isEmpty()) {
            return filaNormal.poll();
        }else {
            return null;
        }
    }
}
