package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        ProductoDTO dto1 = new ProductoDTO(1, "Mouse inalámbrico", 5000.0);
        ProductoDTO dto2 = new ProductoDTO(2, "Ipad", 450000.0);


        ProductoDTO dto3 = new ProductoDTO();
        dto3.setCodigo(3);
        dto3.setNombre("Iphone 14");
        dto3.setPrecio(7000.0);


        List<ProductoDTO> lista = new ArrayList<>();
        lista.add(dto1);
        lista.add(dto2);
        lista.add(dto3);


        System.out.println("Lista de Productos DTO:");
        for (ProductoDTO dto : lista) {
            System.out.println(dto);
        }
    }
}