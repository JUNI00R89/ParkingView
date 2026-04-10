package com.example.application.inicio;

public class Carro extends Vehiculo {

    public Carro(String placa, String nombrePropietario, String id, int horas) {
        super(placa, nombrePropietario, id, horas);
    }

    @Override
    public double calcularPago() {
        return 2000 * horas;
    }
}