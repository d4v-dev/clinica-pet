import java.util.Scanner;

public class ClinicaPetMain {
    private static Animal[] animais = new Animal[100];
    private static Proprietario[] proprietarios = new Proprietario[100];
    private static Veterinario[] veterinarios = new Veterinario[50];
    private static Consulta[] consultas = new Consulta[200];
    
    private static int totalAnimais = 0;
    private static int totalProprietarios = 0;
    private static int totalVeterinarios = 0;
    private static int totalConsultas = 0;
    
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("¨¨Bem-vindo à Clínica Pet!¨¨");

        while (true) {
            System.out.println("\n==== MENU PRINCIPAL ====");
            System.out.println("-- 1. Cadastrar Animal");
            System.out.println("-- 2. Listar Animais");
            System.out.println("-- 3. Ouvir som dos animais");
            System.out.println("-- 4. Cadastrar Proprietário");
            System.out.println("-- 5. Listar Proprietários");
            System.out.println("-- 6. Cadastrar Veterinário");
            System.out.println("-- 7. Listar Veterinários");
            System.out.println("-- 8. Cadastrar Consulta");
            System.out.println("-- 9. Listar Consultas");
            System.out.println("-- 10. Sair");
            System.out.print("Escolha uma opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: cadastrarAnimal(); break;
                case 2: listarAnimais(); break;
                case 3: ouvirSons(); break;
                case 4: cadastrarProprietario(); break;
                case 5: listarProprietarios(); break;
                case 6: cadastrarVeterinario(); break;
                case 7: listarVeterinarios(); break;
                case 8: cadastrarConsulta(); break;
                case 9: listarConsultas(); break;
                case 10:
                    System.out.println("Até Logo!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    public static void cadastrarAnimal() {
        System.out.println("\n++ Cadastrar Animal ++");

        System.out.print("Nome do Animal: ");
        String nome = scanner.nextLine();

        System.out.print("Idade do Animal: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Tipo (1. Cachorro 2. Gato): ");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        Animal animal;

        if (tipo == 1) {
            System.out.print("Raça: ");
            String raca = scanner.nextLine();
            animal = new Cachorro(nome, idade, raca);
        } else {
            System.out.print("É domestico? (s/n): ");
            String resposta = scanner.nextLine().toLowerCase();
            boolean domestico = resposta.equals("s") || resposta.equals("sim");
            animal = new Gato(nome, idade, domestico);
        }

        animais[totalAnimais] = animal;
        totalAnimais++;
        System.out.println("Animal cadastrado com sucesso!");
    }

    public static void listarAnimais() {
        System.out.println("\n---- LISTA DE ANIMAIS ----");

        if (totalAnimais == 0) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }

        for (int i = 0; i < totalAnimais; i++) {
            Animal animal = animais[i];
            System.out.println((i+1) + ". " + animal.getNome() + 
                             " | " + animal.getIdade() + " anos | " + 
                             animal.getEspecie());
        }
    }

    public static void ouvirSons() {
        System.out.println("\n🎵 OUVIR SOM DOS ANIMAIS 🎵");
        
        if (totalAnimais == 0) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }
        
        for (int i = 0; i < totalAnimais; i++) {
            System.out.print(animais[i].getNome() + " diz: ");
            animais[i].emitirSom();
        }
    }

    public static void cadastrarProprietario() {
        System.out.println("\n++ Cadastrar Proprietário ++");
        
        System.out.print("Nome do Proprietário: ");
        String nome = scanner.nextLine();
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        
        Proprietario proprietario = new Proprietario(nome, telefone, cpf);
        proprietarios[totalProprietarios] = proprietario;
        totalProprietarios++;
        
        System.out.println(" Proprietário cadastrado com sucesso!");
    }
    
    public static void listarProprietarios() {
        System.out.println("\n---- LISTA DE PROPRIETÁRIOS ----");
        
        if (totalProprietarios == 0) {
            System.out.println("Nenhum proprietário cadastrado.");
            return;
        }
        
        for (int i = 0; i < totalProprietarios; i++) {
            Proprietario p = proprietarios[i];
            System.out.println((i+1) + ". " + p.getNome() + 
                             " | Tel: " + p.getTelefone() + 
                             " | CPF: " + p.getCpf());
        }
    }
    
    public static void cadastrarVeterinario() {
        System.out.println("\n++ Cadastrar Veterinário ++");
        
        System.out.print("Nome do Veterinário: ");
        String nome = scanner.nextLine();
        
        System.out.print("CRMV: ");
        String crmv = scanner.nextLine();
        
        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        
        Veterinario veterinario = new Veterinario(nome, crmv, especialidade);
        veterinarios[totalVeterinarios] = veterinario;
        totalVeterinarios++;
        
        System.out.println(" Veterinário cadastrado com sucesso!");
    }
    
    public static void listarVeterinarios() {
        System.out.println("\n---- LISTA DE VETERINÁRIOS ----");
        
        if (totalVeterinarios == 0) {
            System.out.println("Nenhum veterinário cadastrado.");
            return;
        }
        
        for (int i = 0; i < totalVeterinarios; i++) {
            Veterinario v = veterinarios[i];
            System.out.println((i+1) + ". Dr. " + v.getNome() + 
                             " | CRMV: " + v.getCrmv() + 
                             " | Especialidade: " + v.getEspecialidade());
        }
    }
    public static void cadastrarConsulta() {
        System.out.println("\n++ Cadastrar Consulta ++");
        
        if (totalAnimais == 0) {
            System.out.println(" É necessário cadastrar um animal primeiro!");
            return;
        }
        
        
        if (totalVeterinarios == 0) {
            System.out.println("É necessário cadastrar um veterinário primeiro!");
            return;
        }
        
        System.out.print("Data da consulta (dd/mm/aaaa): ");
        String data = scanner.nextLine();
        
        System.out.print("Horário: ");
        String horario = scanner.nextLine();
        
    
        System.out.println("\nAnimais disponíveis:");
        listarAnimais();
        System.out.print("Escolha o número do animal: ");
        int numAnimal = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (numAnimal < 0 || numAnimal >= totalAnimais) {
            System.out.println("Animal inválido!");
            return;
        }
        
        // Mostra veterinários disponíveis
        System.out.println("\nVeterinários disponíveis:");
        listarVeterinarios();
        System.out.print("Escolha o número do veterinário: ");
        int numVet = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (numVet < 0 || numVet >= totalVeterinarios) {
            System.out.println(" Veterinário inválido!");
            return;
        }
        
        System.out.print("Diagnóstico/observações: ");
        String diagnostico = scanner.nextLine();
        
        // Cria a consulta
        Consulta consulta = new Consulta(
            data, 
            horario, 
            veterinarios[numVet], 
            animais[numAnimal], 
            diagnostico
        );
        
        consultas[totalConsultas] = consulta;
        totalConsultas++;
        
        System.out.println("Consulta cadastrada com sucesso!");
    }
    
    public static void listarConsultas() {
        System.out.println("\n---- LISTA DE CONSULTAS ----");
        
        if (totalConsultas == 0) {
            System.out.println("Nenhuma consulta cadastrada.");
            return;
        }
        
        for (int i = 0; i < totalConsultas; i++) {
            Consulta c = consultas[i];
            System.out.println("Consulta #" + (i+1) + ":");
            System.out.println("  Data: " + c.getData() + " às " + c.getHora());
            System.out.println("  Animal: " + c.getAnimal().getNome());
            System.out.println("  Veterinário: Dr. " + c.getVeterinario().getNome());
            System.out.println("  Diagnóstico: " + c.getDiagnostico());
            System.out.println();
        }
    }
}