package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ProductoR pro1 = new ProductoR(1, "Jean baggy ", 50000);
        ProductoR pro2 = new ProductoR(2, "Remera overside ", 20000);
        ProductoR pro3 = new ProductoR(3, "Camisaco ", 30000);

        List<ProductoR> lista = new ArrayList<>();
        lista.add(pro1);
        lista.add(pro2);
        lista.add(pro3);

        System.out.println("-----Lista de productos record-----");
        for (ProductoR p : lista){
            System.out.println(p.codigo() + " - " + p.nombre() + " - " + p.precio());

        }

    }
}


