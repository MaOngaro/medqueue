import java.util.LinkedList;

public class FilaTriagem {
    private LinkedList<PacienteNormal> filaNormal;
    private LinkedList<PacientePrioritario> filaPrioritaria;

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
            System.out.print("Nenhum paciente aguardando na fila.");
            return null;
        }
    }
}
