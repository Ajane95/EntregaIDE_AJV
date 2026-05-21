package EntregaIDE_AJV;

public class Main {
	public static void main(String[] args) {
		Cliente cliente1 = new Cliente("Amanda", "amanda@email.com", "600112233");
		Repartidor rep1 = new Repartidor("Carlos", "carlos@email.com", "600445566", "Coruña");
		
		Producto p1 = new Producto("Hamburguesa", 8.50, "comida");
		Producto p2 = new Producto("REfresco", 2.00, "bebida");
		
		Pedido pedido1 = new Pedido(101, "16/05/2026", cliente1);
		cliente1.registrarPedido(pedido1);
		
		pedido1.anhadirProducto(p1);
		pedido1.anhadirProducto(p2);
		pedido1.anhadirProducto(p2);
		
		System.out.println("Total del pedido " + pedido1.calcularTotal() + "€");
		
		pedido1.asignarRepartidor(rep1);
		pedido1.entregarPedido();
	}

}
