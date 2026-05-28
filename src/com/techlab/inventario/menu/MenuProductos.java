package com.techlab.inventario.menu;
import java.util.Scanner;
import com.techlab.inventario.model.Producto;
import com.techlab.inventario.repository.Repositorio;

public class MenuProductos extends Menu {
    private Repositorio<Producto> r;
    public MenuProductos(Scanner s, Repositorio<Producto> r) { super(s); this.r = r; }
    public void mostrarMenu() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n1.Ingresar 2.Listar 3.Consultar 4.Modificar 5.Eliminar 0.Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1: 
                    System.out.print("Nombre: "); String n = s.nextLine();
                    System.out.print("Precio: "); double v = Double.parseDouble(s.nextLine());
                    r.agregar(new Producto(r.listar().size() + 1, n, v));
                    break;
                case 2: System.out.println(r.listar()); break;
                case 3: System.out.println(r.buscarPorCodigo(leerEntero("ID: "))); break;
                case 4: 
                    Producto p = r.buscarPorCodigo(leerEntero("ID a modificar: "));
                    if(p != null) { System.out.print("Nuevo nombre: "); p.setNombre(s.nextLine()); }
                    break;
                case 5: r.eliminar(leerEntero("ID a eliminar: ")); break;
            }
        }
    }
}