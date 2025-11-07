package com.tiendaconPojo.Pojo.modelos;

public class Producto {

    private int id_producto;
    private String nombre;
    private double precio;

    public Producto(){

    }

    public Producto(String nombre, double precio){
        this.nombre = nombre; this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id_producto;
    }

    public void setId(int id) {
        this.id_producto = id;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id_producto +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
