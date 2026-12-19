package com;

public class TarjetaCredito extends MetodoPago implements Reembolsable {
	
	private double limiteCredito;
	
	public TarjetaCredito(String titular, double saldo, double limite) {
	        super(titular, saldo);
	        this.limiteCredito = limite;
	}
	        
	        
	 @Override
	 public boolean procesarPago(double monto) {

	        if (monto > 0 && monto <= saldoDisponible + limiteCredito) {

	            saldoDisponible -= monto;

	            System.out.println("\n==== PAGO CON TARJETA DE CRÉDITO ====");
	            System.out.println("Titular: " + titular);
	            System.out.println("Monto pagado: $" + monto);
	            System.out.println("Pago aprobado.");
	            System.out.println("Saldo restante: $" + saldoDisponible);

	            return true;

	        } else {

	            if (monto <= 0) {
	                System.out.println("Pago rechazado: monto inválido.");
	            } else {
	                System.out.println("Pago rechazado: límite de crédito superado.");
	            }

	            return false;
	        }
	   }
	 
	 @Override
	 public boolean reembolsar(double monto) {
		 
		 if (monto > 0) {
			 saldoDisponible += monto;

	            System.out.println("\n==== COMPROBANTE DE REEMBOLSO ====");
	            System.out.println("Titular: " + titular);
	            System.out.println("Monto devuelto: $" + monto);
	            System.out.println("Reembolso aprobado.");
	            System.out.println("Saldo actualizado: $" + saldoDisponible);

	            return true;

	        } else {

	            System.out.println("Reembolso rechazado: monto inválido.");
	            return false;
	        }
	    }
	 
	 public double getLimiteCredito() {
	        return limiteCredito;
	    }

}
