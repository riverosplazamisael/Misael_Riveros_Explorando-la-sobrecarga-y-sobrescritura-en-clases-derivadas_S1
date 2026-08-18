package com.SpeedFast.model;

public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda (int idPedido, String direccionEntrega){
        super(idPedido, direccionEntrega, "Encomienda");
    }

    @Override
    public void asignarRepartidor(){
        System.out.println("Pedido de encomienda.");
        System.out.println("Validando peso y embalaje.");
        System.out.println("Encomienda lista para ser asignada.");

    }

    @Override
    public void asignarRepartidor(String nombreRepartidor){
        System.out.println("Encomienda asignada a: " + nombreRepartidor);
        System.out.println("Validando peso y embalaje: ");
        System.out.println("Peso y embalaje validados correctamente.");

    }
}
