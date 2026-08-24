package com.SpeedFast.model;



public abstract class Pedido {

    private int idPedido;
    private String direccionEntrega;
    private String tipoPedido;
    private double distanciaKm;


    public Pedido(int idPedido, String direccionEntrega, String tipoPedido, double distanciaKm) {
        this.idPedido = idPedido;
        this.tipoPedido = tipoPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;

    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public String getTipoPedido() {
        return tipoPedido;
    }

    public void setTipoPedido(String tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Buscando repartidor con mochila termica...");
        System.out.println("...El repartidor cuenta con mochila termica!");
        System.out.println("Validando mochila termica... ");
        System.out.println("Pedido de comida asignado a: " + nombreRepartidor);
        System.out.println("...Repartidor asignado correctamente!");
    }


    public void mostrarResumen() {
        System.out.println("ID de pedido: " + idPedido);
        System.out.println("Direccion pedido: " + direccionEntrega);
        System.out.println("Tipo de pedido: " + tipoPedido);
        System.out.println("Km de distancia de pedido: " + distanciaKm + " Km");


    }

    public abstract void calcularTiempoEntrega();



}





