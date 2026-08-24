package com.SpeedFast.model;

public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda(int idPedido, String direccionEntrega, String tipoPedido, double distanciaKm) {
        super(idPedido, direccionEntrega, tipoPedido, distanciaKm);
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Buscando repartidor con mochila termica...");
        System.out.println("...El repartidor cuenta con mochila termica!");
        System.out.println("Validando mochila termica... ");
        System.out.println("Pedido de comida asignado a: " + nombreRepartidor);
        System.out.println("...Repartidor asignado correctamente!");


    }

    @Override
    public void calcularTiempoEntrega(){
        System.out.println("Tiempo total de entrega: " + (20 + 1.5 * getDistanciaKm()) + " minutos");

    }
}