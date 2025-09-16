package org.example;

public class Main {
    public static void main(String[] args) {

        Persona p1 = new Persona("Julian ", 24);
        Persona p2 = new Persona();

        p2.setNombre("Roberto");
        p2.setEdad(37);



        System.out.println(p1);
        System.out.println("------------");
        System.out.println(p2);

        }
    }
