package com.techlab.inventario.menu;
import java.util.Scanner;
public abstract class Menu {
    protected Scanner s;
    public Menu(Scanner s) { this.s = s; }
    protected int leerEntero(String m) { System.out.print(m); return Integer.parseInt(s.nextLine()); }
}