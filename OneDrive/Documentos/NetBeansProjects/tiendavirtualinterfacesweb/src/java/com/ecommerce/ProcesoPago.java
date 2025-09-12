package com.ecommerce;

public interface ProcesoPago {
    void iniciarPago(double monto);
    boolean verificarPago();
    void confirmarPago();
}

