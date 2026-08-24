package com.SpeedFast.model;


public class PedidoExpress extends Pedido {

    public PedidoExpress(int idPedido, String direccionEntrega, String tipoPedido, double distanciaKm) {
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
        int tiempo = 10;

        if(getDistanciaKm() > 5) {
                tiempo += 5;
            System.out.println("Se agregan 5 minutos extra!");


        }
        System.out.println("Tiempo total de entrega: " + tiempo + " minutos");


    }




}

