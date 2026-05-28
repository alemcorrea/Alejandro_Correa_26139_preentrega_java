package com.techlab.inventario;
import java.util.Scanner;
import com.techlab.inventario.model.*;
import com.techlab.inventario.repository.Repositorio;
import com.techlab.inventario.menu.*;

public class App {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Repositorio<Producto> rP = new Repositorio<>();
        Repositorio<Categoria> rC = new Repositorio<>();
        MenuProductos mP = new MenuProductos(s, rP);
        MenuCategorias mC = new MenuCategorias(s, rC);
        int op = -1;
        while(op != 0) {
            System.out.println("\n1.Productos 2.Categorias 0.Salir");
            op = Integer.parseInt(s.nextLine());
            if(op == 1) mP.mostrarMenu();
            else if(op == 2) mC.mostrarMenu();
        }
        s.close();
    }
}