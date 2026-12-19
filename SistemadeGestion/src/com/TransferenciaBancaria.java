package com;

public class TransferenciaBancaria extends MetodoPago {
	
	private static final double COMISION_FIJA = 1.50;
	
	public TransferenciaBancaria(String titular, double saldo) {
	        super(titular, saldo);
	}
	
	@Override
    public boolean procesarPago(double monto) {

        if (monto <= 0) {

            System.out.println("Transferencia rechazada: monto inválido.");
            return false;
        }

        double total = monto + COMISION_FIJA;

        if (saldoDisponible >= total) {

            saldoDisponible -= total;

            System.out.println("\n==== TRANSFERENCIA BANCARIA ====");
            System.out.println("Titular: " + titular);
            System.out.println("Monto de transferencia: $" + monto);
            System.out.println("Comisión fija: $" + COMISION_FIJA);
            System.out.println("Total debitado: $" + total);
            System.out.println("Transferencia aprobada.");
            System.out.println("Saldo restante: $" + saldoDisponible);

            return true;

        } else {

            System.out.println("Transferencia rechazada: fondos insuficientes.");
            return false;
        }
    }

}
