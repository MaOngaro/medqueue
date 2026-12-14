import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new  Scanner(System.in);
        FilaTriagem triagem = new FilaTriagem();
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n=== MEDQUEUE - SISTEMA DE TRIAGEM ===");
            System.out.println("1 - Adicionar Paciente Normal");
            System.out.println("2 - Adicionar Paciente Prioritário");
            System.out.println("3 - Chamar Próximo Paciente");
            System.out.println("4 - Sair");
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

                    int idadeN = -1;

                    //Laço criado para apresentar a mensagem de erro caso o usuário digite idade negativa.
                    while (idadeN < 0) {
                        System.out.print("Digite a idade do paciente: ");
                        
                        try {
                            idadeN = scanner.nextInt();
                            scanner.nextLine();
                            
                            PacienteNormal paciente = new PacienteNormal(nomeN, cpfN, idadeN);
                            triagem.addNormal(paciente);
                            System.out.printf("Paciente %s (CPF: %s) cadastrado com sucesso.\n", nomeN, cpfN);
                        }catch (IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }catch (InputMismatchException e) {
                            System.out.println("Digite um número.");
                            scanner.nextLine();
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

                    int idadeP = -1;

                    //Laço criado para apresentar a mensagem de erro caso o usuário digite idade negativa.
                    while (idadeP < 0) {
                        System.out.print("Digite a idade do paciente: ");
                        
                        try {
                            idadeP = scanner.nextInt();
                            scanner.nextLine();

                            PacientePrioritario pacienteP = new PacientePrioritario(nomeP, cpfP, idadeP, tipoP);
                            triagem.addPrioritario(pacienteP);
                            System.out.printf("Paciente Prioritario %s cadastrado com sucesso.\n", nomeP);
                        }catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }catch (InputMismatchException e) {
                            System.out.println("Digite um número.");
                            scanner.nextLine();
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
}
