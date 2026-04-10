package com.example.application.inicio;

public abstract class Vehiculo {

    protected String placa;
    protected String nombrePropietario;
    protected String id;
    protected int horas;

    //  Constructor vacío (sobrecarga)
    public Vehiculo() {
    }

    //  Constructor solo con placa (sobrecarga)
    public Vehiculo(String placa) {
        this.placa = placa;
    }

    //  Constructor con placa y propietario (sobrecarga)
    public Vehiculo(String placa, String nombrePropietario) {
        this.placa = placa;
        this.nombrePropietario = nombrePropietario;
    }

    //  Constructor completo (sobrecarga)
    public Vehiculo(String placa, String nombrePropietario, String id, int horas) {
        this.placa = placa;
        this.nombrePropietario = nombrePropietario;
        this.id = id;
        this.horas = horas;
    }

    //  MÉTODO ABSTRACTO 
    public abstract double calcularPago();

    //  SOBRECARGA DE MÉTODOS
    // Método con horas actuales
    public double calcularPago(int horas) {
        this.horas = horas;
        return calcularPago();
    }

    // Método con horas y descuento
    public double calcularPago(int horas, double descuento) {
        this.horas = horas;
        return calcularPago() - (calcularPago() * descuento);
    }

    // Getters
    public String getPlaca() { return placa; }
    public String getNombrePropietario() { return nombrePropietario; }
    public String getId() { return id; }
    public int getHoras() { return horas; }

    // Setters
    public void setPlaca(String placa) { this.placa = placa; }
    public void setNombrePropietario(String nombrePropietario) { this.nombrePropietario = nombrePropietario; }
    public void setId(String id) { this.id = id; }
    public void setHoras(int horas) { this.horas = horas; }
}