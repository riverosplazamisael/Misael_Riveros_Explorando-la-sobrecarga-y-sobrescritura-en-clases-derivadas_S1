//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package app;

import com.SpeedFast.model.Pedido;
import com.SpeedFast.model.PedidoEncomienda;
import com.SpeedFast.model.PedidoComida;
import com.SpeedFast.model.PedidoExpress;


public class Main {

    public static void main(String[] args) {

        PedidoComida pedidoComida =
                new PedidoComida(2584, "Av. Las Flores 123", "Delivery", 25);

        PedidoEncomienda pedidoEncomienda =
                new PedidoEncomienda(7534, "Av. Los Aromos 456", "Encomienda", 10);

        PedidoExpress pedidoExpress =
                new PedidoExpress(3925, "Av. Central 789", "Entrega Carta", 8);


        System.out.println("    ===== SPEEDFAST =====   ");

        System.out.println("\n--- PREPARANDO PEDIDO COMIDA ---");
        pedidoComida.asignarRepartidor("Carlos");
        System.out.println("\n--- DATOS PEDIDO COMIDA ---");
        pedidoComida.mostrarResumen();
        pedidoComida.calcularTiempoEntrega();

        System.out.println("---------------------------");

        System.out.println("\n--- PREPARANDO ENCOMIENDA ---");
        pedidoEncomienda.asignarRepartidor("Pedro");
        System.out.println("\n--- DATOS DE ENCOMIENDA ---");
        pedidoEncomienda.mostrarResumen();
        pedidoEncomienda.calcularTiempoEntrega();

        System.out.println("----------------------------");

        System.out.println("\n--- PREPARANDO PEDIDO EXPRESS ---");
        pedidoExpress.asignarRepartidor("Juan");
        System.out.println("\n--- DATOS DE PEDIDO EXPRESS ---");
        pedidoExpress.mostrarResumen();
        pedidoExpress.calcularTiempoEntrega();
    }
}