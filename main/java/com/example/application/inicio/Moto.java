package com.example.application.inicio;

public class Moto extends Vehiculo {

    public Moto(String placa, String nombrePropietario, String id, int horas) {
        super(placa, nombrePropietario, id, horas);
    }

    @Override
    public double calcularPago() {
        return 1000 * horas;
    }
}