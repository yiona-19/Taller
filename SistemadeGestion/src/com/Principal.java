package com;

public class Principal {

	public static void main(String[] args) {
		
		TarjetaCredito tarjeta = new TarjetaCredito("Jhonatan Rodriguez", 800.00, 147.00);

	    TransferenciaBancaria transferencia = new TransferenciaBancaria("Fernando Yepez", 1258.00);
	    
	    MetodoPago[] metodos = {tarjeta,transferencia};
	    
	    
	    System.out.println("\n==== TOTAL DE MÉTODOS CREADOS ====");

        System.out.println(MetodoPago.totalMetodosCreados);


        System.out.println("\n==== PAGOS EN USD ====");

        for (int i = 0; i < metodos.length; i++) {
            metodos[i].procesarPago(896.00);
        }
        
        
        System.out.println("\n==== PAGO MULTIMONEDA ====");

        tarjeta.procesarPago(136.00, "EUR");
        
        
        System.out.println("\n==== REEMBOLSOS ====");

        for (int i = 0; i < metodos.length; i++) {
            if (metodos[i] instanceof Reembolsable) {
                Reembolsable reembolso = (Reembolsable) metodos[i];
                reembolso.mostrarPoliticaReembolso();
                reembolso.reembolsar(29.00);
            } else {
                System.out.println("El método de pago de " + metodos[i].getTitular() + " no permite reembolsos.");
            }
        }
        
        
        System.out.println("\n==== RESUMEN FINAL ====");

        for (int i = 0; i < metodos.length; i++) {
            System.out.println("Titular: " + metodos[i].getTitular());
            System.out.println("Saldo final: $" + metodos[i].getSaldoDisponible());
        }

        System.out.println("\nTotal de métodos creados: " + MetodoPago.totalMetodosCreados);
    }

}
