package com.SpeedFast.model;

public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega, String tipoPedido, double distanciakm) {
        super(idPedido, direccionEntrega, tipoPedido, distanciakm);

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
        System.out.println("Tiempo total de entrega: " + (15 + 2 * getDistanciaKm()) + " minutos");




    }





}