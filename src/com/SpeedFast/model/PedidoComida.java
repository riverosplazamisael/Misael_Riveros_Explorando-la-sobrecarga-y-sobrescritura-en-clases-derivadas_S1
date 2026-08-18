package com.SpeedFast.model;

public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega){
        super(idPedido, direccionEntrega, "Comida");

    }

    @Override
    public void asignarRepartidor(){
        System.out.println("Pedido de comida.");
        System.out.println("Buscando repartidor con mochila termica.");
        System.out.println("Repartidor asignado correctamente.");

    }

    @Override
    public void asignarRepartidor(String nombreRepartidor){
        System.out.println("Pedido de comida asignado a: " + nombreRepartidor);
        System.out.println("Validando mochila termica: ");
        System.out.println("El repartidor cuenta con mochila termica");

    }
}
