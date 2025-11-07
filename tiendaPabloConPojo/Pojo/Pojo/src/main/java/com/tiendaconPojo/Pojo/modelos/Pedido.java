package com.tiendaconPojo.Pojo.modelos;

import java.util.Date;

public class Pedido {

    private int id_pedido;
    private String fecha;
    private int cantidad;
    private double importe;
    private Customer id_cliente;
    private Producto id_producto;

    public Pedido(){

    }


    public Pedido(String fecha, int cantidad, double importe, Customer c1, Producto p1){
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.importe = importe;
        this.id_cliente = c1;
        this.id_producto = p1;

    }

    public Customer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Customer id_cliente) {
        this.id_cliente = id_cliente;
    }

    public Producto getId_producto() {
        return id_producto;
    }

    public void setId_producto(Producto id_producto) {
        this.id_producto = id_producto;
    }

    public int getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(int id_pedido) {
        this.id_pedido = id_pedido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id_pedido=" + id_pedido +
                ", id_cliente=" + id_cliente +
                ", id_producto=" + id_producto +
                '}';
    }
}
