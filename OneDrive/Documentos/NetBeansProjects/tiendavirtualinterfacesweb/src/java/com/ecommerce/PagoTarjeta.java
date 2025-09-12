package com.ecommerce;

public class PagoTarjeta implements ProcesoPago {
    @Override
    public void iniciarPago(double monto) {
        System.out.println("Iniciando pago con tarjeta. Monto: $" + monto);
    }
    @Override
    public boolean verificarPago() {
        System.out.println("Verificando pago con tarjeta...");
        return true;
    }
    @Override
    public void confirmarPago() {
        System.out.println("Pago con tarjeta confirmado.");
    }
}
