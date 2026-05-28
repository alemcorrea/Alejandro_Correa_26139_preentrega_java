package com.techlab.inventario.menu;
import java.util.Scanner;
import com.techlab.inventario.model.Categoria;
import com.techlab.inventario.repository.Repositorio;

public class MenuCategorias extends Menu {
    private Repositorio<Categoria> r;
    public MenuCategorias(Scanner s, Repositorio<Categoria> r) { super(s); this.r = r; }
    public void mostrarMenu() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n1.Ingresar 2.Listar 3.Consultar 4.Modificar 5.Eliminar 0.Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1: 
                    System.out.print("Nombre: "); String n = s.nextLine();
                    r.agregar(new Categoria(r.listar().size() + 1, n));
                    break;
                case 2: System.out.println(r.listar()); break;
                case 3: System.out.println(r.buscarPorCodigo(leerEntero("ID: "))); break;
                case 4: 
                    Categoria c = r.buscarPorCodigo(leerEntero("ID a modificar: "));
                    if(c != null) { System.out.print("Nuevo nombre: "); c.setNombre(s.nextLine()); }
                    break;
                case 5: r.eliminar(leerEntero("ID a eliminar: ")); break;
            }
        }
    }
}