package com.SpeedFast.model;


public class PedidoExpress extends Pedido {

    public PedidoExpress(int idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Compra Express");
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Pedido de compra express.");
        System.out.println("Buscando repartidor más cercano con disponibilidad inmediata.");
        System.out.println("Repartidor asignado correctamente.");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Compra express asignada a: " + nombreRepartidor);
        System.out.println("Verificando disponibilidad inmediata...");
        System.out.println("Repartidor disponible y listo para realizar el pedido.");
    }
}