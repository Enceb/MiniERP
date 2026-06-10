package com.sneakerstock.model;

public class Cliente {

    private int id;

    private String nombre;

    private String telefono;

    private String correo;

    private int puntos;

    private double gastadoTotal;


    public Cliente() {

    }


    public Cliente(String nombre,String telefono,String correo){

        this.nombre=nombre;

        this.telefono=telefono;

        this.correo=correo;
    }


    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id=id;
    }


    public String getNombre() {

        return nombre;
    }

    public void setNombre(String nombre) {

        this.nombre=nombre;
    }


    public String getTelefono() {

        return telefono;
    }

    public void setTelefono(String telefono) {

        this.telefono=telefono;
    }


    public String getCorreo() {

        return correo;
    }

    public void setCorreo(String correo) {

        this.correo=correo;
    }


    public int getPuntos() {

        return puntos;
    }

    public void setPuntos(int puntos) {

        this.puntos=puntos;
    }


    public double getGastadoTotal() {

        return gastadoTotal;
    }

    public void setGastadoTotal(double gastadoTotal) {

        this.gastadoTotal=gastadoTotal;
    }

}