package com.techlab.inventario.model;
import com.techlab.inventario.interfaces.Identificable;

public class Categoria implements Identificable {
    private int id;
    private String nombre;
    public Categoria(int id, String nombre) { this.id = id; this.nombre = nombre; }
    @Override public int getCodigo() { return id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    @Override public String toString() { return "ID: " + id + " | Categoria: " + nombre; }
}