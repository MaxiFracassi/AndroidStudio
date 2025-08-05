package com.fracassi858.miagenda.contacto;

public class Contacto {

    private final String nombre;
    private final String apellido;
    private final int numero;
    private final String domicilio;
    private final String genero;


    public Contacto(String nombre, String apellido, int numero, String domicilio, String genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numero = numero;
        this.domicilio = domicilio;
        this.genero = genero;

    }

    public String getNombre(){ return nombre;}
    public String getApellido(){ return apellido;}
    public  int getNumero(){return numero;}
    public String getDomicilio(){return domicilio;}
    public String getGenero(){return genero;}



}
