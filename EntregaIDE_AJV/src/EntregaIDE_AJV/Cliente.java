package EntregaIDE_AJV;

import java.util.ArrayList;

public class Cliente extends Usuario{
	private ArrayList<Pedido> pedidosAsociados;
	
	public Cliente (String nombre, String email, String telefono){
		super (nombre, email, telefono);
		this.pedidosAsociados = new ArrayList<>();
	}
	
	public void registrarPedido(Pedido p) {
		this.pedidosAsociados.add(p);
	}
	
	public ArrayList<Pedido> getPedidosAsociados(){
		return pedidosAsociados;
	}

}
