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
                new PedidoComida(1, "Av. Las Flores 123");

        PedidoEncomienda pedidoEncomienda =
                new PedidoEncomienda(2, "Av. Los Aromos 456");

        PedidoExpress pedidoExpress =
                new PedidoExpress(3, "Av. Central 789");


        System.out.println("===== SPEEDFAST =====");

        System.out.println("\n--- PEDIDO COMIDA ---");
        pedidoComida.asignarRepartidor();
        pedidoComida.asignarRepartidor("Carlos");

        System.out.println("\n--- PEDIDO ENCOMIENDA ---");
        pedidoEncomienda.asignarRepartidor();
        pedidoEncomienda.asignarRepartidor("Pedro");

        System.out.println("\n--- PEDIDO EXPRESS ---");
        pedidoExpress.asignarRepartidor();
        pedidoExpress.asignarRepartidor("Juan");
    }
}