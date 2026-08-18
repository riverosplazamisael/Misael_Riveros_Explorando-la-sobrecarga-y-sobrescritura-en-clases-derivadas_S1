package com.SpeedFast.model;

import javax.crypto.spec.PSource;

public class Pedido {

    int idPedido;
    String direccionEntrega;
    String tipoPedido;

    public Pedido(int idPedido, String direccionEntrega, String tipoPedido) {
        this.idPedido = idPedido;
        this.tipoPedido = tipoPedido;
        this.direccionEntrega = direccionEntrega;
    }

    public void asignarRepartidor(){
        System.out.println("Asignando repartidor para el pedido" + idPedido);

    }

    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Repartidor asignado" + nombreRepartidor);

    }



}
