package com;
import java.util.UUID;

public abstract class MetodoPago {

    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;

    public static int totalMetodosCreados;

    static {
        totalMetodosCreados = 0;

        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
    	idAuditoria = "AUD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        totalMetodosCreados++;

        System.out.println("[AUDITORÍA] Instrumento #" + totalMetodosCreados + " creado con ID: " + idAuditoria);
    }
    
    public MetodoPago(String titular, double saldo) {
        this.titular = titular;
        this.saldoDisponible = saldo;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {

        if (monto <= 0 || moneda == null) {
            System.out.println("Monto o moneda inválidos.");
            return false;
        }

        double tasa = 1.0;

        switch (moneda.toUpperCase()) {
            case "EUR":
                tasa = 1.10;
                break;

            case "MXN":
                tasa = 0.055;
                break;
        }

        double montoConvertido = monto * tasa;

        System.out.println("\n===== CONVERSIÓN DE MONEDA =====");
        System.out.println("Moneda original: " + moneda);
        System.out.println("Monto original: " + monto);
        System.out.println("Tasa aplicada: " + tasa);
        System.out.println("Monto convertido a USD: " + montoConvertido);

        return procesarPago(montoConvertido);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }
}
