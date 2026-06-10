package com.sneakerstock.model;

public class Venta {

    private int id;

    private int clienteId;

    private int productoId;

    private int cantidad;

    private double total;

    public Venta(
            int clienteId,
            int productoId,
            int cantidad,
            double total
    ){

        this.clienteId=clienteId;
        this.productoId=productoId;
        this.cantidad=cantidad;
        this.total=total;

    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public int getClienteId(){
        return clienteId;
    }

    public int getProductoId(){
        return productoId;
    }

    public int getCantidad(){
        return cantidad;
    }

    public double getTotal(){
        return total;
    }

}