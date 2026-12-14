public class PacientePrioritario extends Pessoa {
    private String tipoPrioridade;

    public PacientePrioritario(String nome, String cpf, int idade, String tipoPrioridade) {
        super(nome, cpf, idade);
        this.tipoPrioridade = tipoPrioridade;
    }

    public String getTipoPrioridade() {
        return tipoPrioridade;
    }

}
