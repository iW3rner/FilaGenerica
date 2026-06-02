public class Main {
    public static void main(String[] args) {

     
        //FILA DE CLIENTES
      
        Fila<Cliente> filaClientes = new Fila<>();

        filaClientes.adicionar(
            new Cliente("João", "111.111.111-11"));
        filaClientes.adicionar(
            new Cliente("Maria", "222.222.222-22"));

        System.out.println("=== CLIENTES ===");

        filaClientes.listar();

        System.out.println("\nPrimeiro:");
        System.out.println(filaClientes.primeiro());

        System.out.println("\nRemovido:");
        System.out.println(filaClientes.proximo());

        System.out.println("\nRestantes:");
        filaClientes.listar();

        System.out.println("Quantidade: "
                + filaClientes.quantidade());


      
        //FILA DE CHAMADOS
      
        Fila<Chamado> filaChamados = new Fila<>();

        filaChamados.adicionar(
            new Chamado(101, "Erro no sistema"));
        filaChamados.adicionar(
            new Chamado(102, "Problema na impressora"));

        System.out.println("\n=== CHAMADOS ===");

        filaChamados.listar();

        System.out.println("\nPrimeiro:");
        System.out.println(filaChamados.primeiro());

        System.out.println("\nRemovido:");
        System.out.println(filaChamados.proximo());

        System.out.println("\nRestantes:");
        filaChamados.listar();

        System.out.println("Quantidade: "
                + filaChamados.quantidade());


      
        //FILA DE PEDIDOS
        
        Fila<Pedido> filaPedidos = new Fila<>();

        filaPedidos.adicionar(
            new Pedido(1, 250.50));
        filaPedidos.adicionar(
            new Pedido(2, 399.90));

        System.out.println("\n=== PEDIDOS ===");

        filaPedidos.listar();

        System.out.println("\nPrimeiro:");
        System.out.println(filaPedidos.primeiro());

        System.out.println("\nRemovido:");
        System.out.println(filaPedidos.proximo());

        System.out.println("\nRestantes:");
        filaPedidos.listar();

        System.out.println("Quantidade: "
                + filaPedidos.quantidade());
    }
}