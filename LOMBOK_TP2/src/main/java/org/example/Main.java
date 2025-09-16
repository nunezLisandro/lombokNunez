package org.example;

public class Main {
    public static void main(String[] args) {

        Usuario user1 = Usuario.builder()
                .id(1L)
                .nombre("Tomás")
                .email("tomas@gmail.com")
                .build();

        Usuario user2 = Usuario.builder()
                .id(2L)
                .nombre("Máximo")
                .email("maximo@gmail.com")
                .build();

        System.out.println(user1);
        System.out.println("-------");
        System.out.println(user2);
    }
}


