package com.example.application.views.parki;

import com.example.application.inicio.InterfazParking;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("parking")
public class ParkiView extends VerticalLayout implements InterfazParking {

    public ParkiView() {

        setAlignItems(Alignment.CENTER); // Centrar todo

        H2 titulo = new H2("Sistema de Parqueadero PRO ");
        titulo.getStyle()
                .set("color", "white")
                .set("background-color", "#222")
                .set("padding", "15px")
                .set("border-radius", "10px")
                .set("width", "100%")
                .set("text-align", "center");

        // NUEVO: Campo placa
        TextField txtPlaca = new TextField("Placa del vehículo");

        TextField txtHoras = new TextField("Horas");

        ComboBox<String> cbTipo = new ComboBox<>("Tipo de Vehículo");
        cbTipo.setItems("Carro", "Moto", "Camion");

        Button btnCalcular = new Button("Calcular ");
        Button btnLimpiar = new Button("Limpiar ");

        Span lblTotal = new Span("Total: $0");

        H4 precios = new H4("Carros: 2000 | Motos: 1000 | Camión: 3000");

        // 🎨 Cambio de color según tipo
        cbTipo.addValueChangeListener(e -> {
            String tipo = e.getValue();
            if (tipo != null) {
                switch (tipo) {
                    case "Carro":
                        titulo.getStyle().set("background-color", "#3498db");
                        break;
                    case "Moto":
                        titulo.getStyle().set("background-color", "#2ecc71");
                        break;
                    case "Camion":
                        titulo.getStyle().set("background-color", "#e74c3c");
                        break;
                }
            }
        });

        // 🧠 BOTÓN CALCULAR MEJORADO
        btnCalcular.addClickListener(e -> {
            try {
                if (txtPlaca.isEmpty() || txtHoras.isEmpty() || cbTipo.isEmpty()) {
                    Notification.show(" Complete todos los campos gay");
                    return;
                }

                int horas = Integer.parseInt(txtHoras.getValue());
                String tipo = cbTipo.getValue();

                double total = calcularPrecio(tipo, horas);

                // 🎁 DESCUENTO
                if (horas >= 5) {
                    total *= 0.9; // 10% descuento
                    Notification.show(" Descuento del 10% aplicado");
                }

                lblTotal.setText("Total: $" + total + " | Placa: " + txtPlaca.getValue());

            } catch (Exception ex) {
                Notification.show(" Error: ingrese datos válidos");
            }
        });

        // 🔄 BOTÓN LIMPIAR
        btnLimpiar.addClickListener(e -> {
            txtPlaca.clear();
            txtHoras.clear();
            cbTipo.clear();
            lblTotal.setText("Total: $0");
        });

        add(titulo, txtPlaca, cbTipo, txtHoras, btnCalcular, btnLimpiar, lblTotal, precios);
    }

    @Override
    public double calcularPrecio(String tipo, int horas) {
        switch (tipo) {
            case "Carro": return 2000 * horas;
            case "Moto": return 1000 * horas;
            case "Camion": return 3000 * horas;
            default: return 0;
        }
    }
}