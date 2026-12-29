import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    public static void exibirMenu() {
        System.out.println("\n=== MEDQUEUE - SISTEMA DE TRIAGEM ===");
        System.out.println("1 - Adicionar Paciente Normal");
        System.out.println("2 - Adicionar Paciente Prioritário");
        System.out.println("3 - Chamar Próximo Paciente");
        System.out.println("4 - Sair");
    }

    public static void main(String[] args) {

        Scanner scanner = new  Scanner(System.in);
        FilaTriagem triagem = new FilaTriagem();
        int opcao = 0;

        while (opcao != 4) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
            }catch (InputMismatchException e) {
                System.out.println("Digite um número.");
                scanner.nextLine();
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do paciente: ");
                    String nomeN = scanner.nextLine();

                    System.out.print("Digite o CPF do paciente: ");
                    String cpfN = scanner.nextLine();

                    while (true){
                        int idadeN = lerInteiro(scanner, "Digite a idade do paciente: ");

                        try {
                            PacienteNormal paciente = new PacienteNormal(nomeN, cpfN, idadeN);
                            triagem.addNormal(paciente);
                            System.out.printf("Paciente %s (CPF: %s) cadastrado com sucesso.\n", nomeN, cpfN);
                            break;
                        }catch (IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }
                    }       
                    break;

                case 2:
                    System.out.print("Digite o tipo de prioridade (ex: idoso, gestante, PCD): ");
                    String tipoP = scanner.nextLine();
                    
                    System.out.print("Digite o nome do paciente: ");
                    String nomeP = scanner.nextLine();

                    System.out.print("Digite o CPF do paciente: ");
                    String cpfP = scanner.nextLine();

                    while (true) {
                        int idadeP = lerInteiro(scanner, "Digite a idade do paciente: ");

                        try {
                            PacientePrioritario pacienteP = new PacientePrioritario(nomeP, cpfP, idadeP, tipoP);
                            triagem.addPrioritario(pacienteP);
                            System.out.printf("Paciente Prioritario %s cadastrado com sucesso.\n", nomeP);
                            break;
                        }catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;

                case 3:
                    Pessoa atendido = triagem.chamarProximo();
                    if (atendido != null) {
                        System.out.printf("Atendimento: chamando %s\n", atendido.getNome());
                    }

                    break;

                case 4:
                    System.out.println("Sistema MedQueue encerrado.");

                    break;
                
                default:
                    System.out.println("Opção Inválida. Escolha uma alternativa.");
                    break;
            }
        }

        scanner.close();
    }

    public static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int numero = scanner.nextInt();
                scanner.nextLine();
                return numero;
            }catch (InputMismatchException e) {
                System.out.println("Digite um número.");
                scanner.nextLine();
            }
        }
    }
}
