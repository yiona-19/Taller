package com;

public interface Reembolsable {
	
	public boolean reembolsar(double monto);

    public default void mostrarPoliticaReembolso() {
        System.out.println("Política de reembolso: 30 días calendario.");
    }

}
