package EntregaIDE_AJV;

import java.util.ArrayList;

public class Pedido {
	private int identificador;
	private String fechaPedido;
	private String estado; //pendiente, en reparto, entregado, cancelado
	private Cliente cliente;
	private Repartidor repartidor;
	private ArrayList<Producto>listaProductos;
	

	public Pedido(int identificador, String fechaPedido, Cliente cliente) {
		this.identificador = identificador;
		this.fechaPedido = fechaPedido;
		this.estado = "pendiente"; //estado inicial
		this.cliente = cliente;
		this.repartidor = null; // sin repartidor al iniciar
		this.listaProductos = new ArrayList<>();
	}
	
	public boolean anhadirProducto(Producto nuevoProducto) {
		for(Producto p : listaProductos) {
			if (p.getNombre().equalsIgnoreCase(nuevoProducto.getNombre())) {
				System.out.println("Error: El producto " + nuevoProducto.getNombre() + "ya está en el pedido");
				return false;
			}
		}
		listaProductos.add(nuevoProducto);
		return true;
	}
	
	public double calcularTotal() {
		double total = 0;
		for (Producto p : listaProductos) {
			total += p.getPrecio();
		}
		return total;
	}
	
	public void asignarRepartidor(Repartidor r) {
		if (listaProductos.isEmpty()) {
			System.out.println("Error: No se puede asignar repartidor a un pedido sin productos");
			return;
		}
		if(r.isDisponible()) {
			this.repartidor = r;
			this.estado = "en reparto";
			r.setDisponible(false);
			System.out.println("Pedido " + identificador + " asignado a " + r.getNombre() + "no está disponible");
		} else {
			System.out.println("Error: El repartidor " + r.getNombre() + "no está disponible");
		}
	}
	
	public void entregarPedido() {
		if (!this.estado.equals("en reparto")){
			System.out.println("Error: No se puede entregar un pedido que no está en reparto");
			return;
		}
		this.estado = "entregado";
		if (this.repartidor != null) {
			this.repartidor.setDisponible(true);
		}
		System.out.println("Pedido " + identificador + "ENTREGADO CON ÉXITO");
	}

	public int getIdentificador() {
		return identificador;
	}

	public String getEstado() {
		return estado;
	}

	public Repartidor getRepartidor() {
		return repartidor;
	}
	
	
	

}
