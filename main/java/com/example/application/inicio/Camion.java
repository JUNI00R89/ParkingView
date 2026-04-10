package com.example.application.inicio;

public class Camion extends Vehiculo {

    public Camion(String placa, String nombrePropietario, String id, int horas) {
        super(placa, nombrePropietario, id, horas);
    }

    @Override
    public double calcularPago() {
        return 3000 * horas;
    }
}