package com.techlab.inventario.model;
import com.techlab.inventario.interfaces.*;

public class Producto implements Identificable, Calculable {
    private int id;
    private String nombre;
    private double valor;
    public Producto(int id, String nombre, double valor) { this.id = id; this.nombre = nombre; this.valor = valor; }
    @Override public int getCodigo() { return id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    @Override public double calcularPrecioFinal() { return this.valor * 1.21; }
    @Override public String toString() { return "ID: " + id + " | " + nombre + " | Final: $" + calcularPrecioFinal(); }
}