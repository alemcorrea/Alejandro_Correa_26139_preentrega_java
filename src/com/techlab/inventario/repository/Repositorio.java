package com.techlab.inventario.repository;
import java.util.*;
import com.techlab.inventario.interfaces.Identificable;

public class Repositorio<T extends Identificable> {
    private List<T> lista = new ArrayList<>();
    public void agregar(T o) { lista.add(o); }
    public List<T> listar() { return new ArrayList<>(lista); }
    public T buscarPorCodigo(int id) {
        for (T o : lista) if (o.getCodigo() == id) return o;
        return null;
    }
    public void eliminar(int id) { lista.removeIf(o -> o.getCodigo() == id); }
}