package com.ecommerce;

public class PagoPayPal implements ProcesoPago {
    @Override
    public void iniciarPago(double monto) {
        System.out.println("Iniciando pago con PayPal. Monto: $" + monto);
    }
    @Override
    public boolean verificarPago() {
        System.out.println("Verificando pago con PayPal...");
        return true;
    }
    @Override
    public void confirmarPago() {
        System.out.println("Pago con PayPal confirmado.");
    }
}
