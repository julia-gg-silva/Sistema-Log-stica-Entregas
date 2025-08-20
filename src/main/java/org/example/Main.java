package org.example;

import com.sun.security.jgss.GSSUtil;
import org.example.dao.ClienteDAO;
import org.example.dao.EntregaDAO;
import org.example.dao.MotoristaDAO;
import org.example.dao.PedidoDAO;
import org.example.model.*;

import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        menuPrincipal();

    }

    public static void menuPrincipal() {
        int opcao = 0;

        do {
            System.out.println("===Entregas===");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Motorista");
            System.out.println("3. Criar Pedido");
            System.out.println("4. Atribuir Pedido a Motorista");
            System.out.println("5. Registrar Evento de Entrega");
            System.out.println("6. Atualizar Status da Entrega");
            System.out.println("7. Listar Todas as Entregas com Cliente e Motorista");
            System.out.println("8. Relatório: Total de Entregas por Motorista");
            System.out.println("9. Relatório: Clientes com Maior Volume Entregue");
            System.out.println("10. Relatório: Pedidos Pendentes por Estado");
            System.out.println("11. Relatório: Entregas Atrasadas por Cidade");
            System.out.println("12. Buscar Pedido por CPF/CNPJ do Cliente");
            System.out.println("13. Cancelar Pedido");
            System.out.println("14. Excluir Entrega");
            System.out.println("15. Excluir Cliente");
            System.out.println("16. Excluir Motorista");
            System.out.println("0. Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 0: {
                    System.out.println("Saindo do sistema...");
                    break;
                }
                case 1 : {
                    cadastrarCliente();
                    break;
                }
                case 2: {
                    cadastrarMotorista();
                    break;
                }
                case 3: {
                    criarPedido();
                    break;
                }
                case 4: {
                    atribuirPedido();
                    break;
                }
                case 5: {
                    registrarEntrega();
                }
            }


        } while (opcao !=0);

    }

    private static void registrarEntrega() {
        EntregaDAO entregaDAO = new EntregaDAO();
        System.out.println("---Registrar Entrega---");

        for(Entrega entrega : entregaDAO.listarEntregas()){
            System.out.println(entrega);
        }

        System.out.println("Informe o ID da entrega que deseja atualizar o status para EMTREGUE: ");
        int idEntrega = sc.nextInt();
        sc.nextLine();

        System.out.println("Adicione uma descrição à entrega: ");
        String descricao = sc.nextLine();

        LocalDate data_entrega = LocalDate.now();

        HistoricoEntrega hisentrega = new HistoricoEntrega(idEntrega, data_entrega, descricao);
    }

    private static void atribuirPedido() {
        EntregaDAO entregaDao = new EntregaDAO();
        PedidoDAO pedidoDAO = new PedidoDAO();
        MotoristaDAO motoristaDAO = new MotoristaDAO();
        System.out.println("---Atribuir Pedido ao Motorista---");

        for(Pedido pedido : pedidoDAO.listarPedidos()){
            System.out.println(pedido);
        }

        System.out.println("Informe o ID do pedido que deseja atribuir ao motorista: ");
        int idPedido = sc.nextInt();


        for(Motorista motorista : motoristaDAO.listarMotoristas()){
            System.out.println(motorista);
        }

        System.out.println("Informe o ID do motorista que deseja: ");
        int idMotorista = sc.nextInt();

        LocalDate data_saida = LocalDate.now();

        Entrega entrega = new Entrega(idPedido, idMotorista, data_saida, StatusEntrega.EM_ROTA);
        entregaDao.gerarEntrega(entrega);
    }

    private static void criarPedido() {
        PedidoDAO pedidodao = new PedidoDAO();
        ClienteDAO clientedao = new ClienteDAO();

        System.out.println("--- Criar Pedido---");

        System.out.println("-Lista de clientes-");
        for(Cliente cliente : clientedao.listarCLientes()){
            System.out.println(cliente);
        }
        System.out.println("Informe o ID do cliente que deseja atribuir ao pedido: ");
        int idCliente = sc.nextInt();
        sc.nextLine();

        System.out.println("Informe a quantidade de itens no pedido: ");
        int volume_m3 = sc.nextInt();
        sc.nextLine();

        System.out.println("Informe o peso (KG) da carga total: ");
        double peso = sc.nextDouble();

        LocalDate dataPedido = LocalDate.now();


        Pedido pedido = new Pedido(idCliente, dataPedido, volume_m3, peso, StatusPedido.PENDENTE);
        pedidodao.criarPedido(pedido);
    }

    private static void cadastrarMotorista() {
        MotoristaDAO dao = new MotoristaDAO();

        System.out.println("---Cadastrar Motorista---");

        System.out.println("Informe o nome do motorista: ");
        String nome = sc.nextLine();

        System.out.println("Informe a CNH do motorista: ");
        String cnh = sc.nextLine();

        System.out.println("Informe a placa do veiculo do motorista: ");
        String veiculo = sc.nextLine();

        System.out.println("Informe a cidade base de saída do motorista: ");
        String cidade_base = sc.nextLine();

        Motorista motorista = new Motorista(nome,cnh, veiculo, cidade_base);
        dao.cadastrarMotorista(motorista);
    }

    private static void cadastrarCliente() {
        ClienteDAO dao = new ClienteDAO();
        System.out.println("---Cadastrar Cliente---");

        System.out.println("Informe o nome do cliente: ");
        String nome = sc.nextLine();

        System.out.println("Informe O CPF ou CNPJ do cliente: ");
        String cpf_cnpj = sc.nextLine();

        System.out.println("Informe o endereço do cliente: ");
        String endereco = sc.nextLine();

        System.out.println("Informe a cidade do cliente: ");
        String cidade = sc.nextLine();

        System.out.println("Informe o estado do cliente: ");
        String estado = sc.nextLine();

        Cliente cliente = new Cliente(nome,cpf_cnpj, endereco, cidade, estado);
        dao.cadastrarCliente(cliente);
    }
}