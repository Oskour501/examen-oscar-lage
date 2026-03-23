/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examencontornos;

/**
 *
 * @author oscarll
 */
public class Factura {
    private String numeroFactura;
    private String fecha;
    private double baseImponible;
    private double totalConIVA;
    
    public Factura(String numero, String fecha, double importe) {
        numeroFactura = numero;
        this.fecha = fecha;
        baseImponible = importe;
        totalConIVA = baseImponible * IVA; // IVA del 21%
    }
    private static final double IVA = 1.21;
    
    public void mostrarFactura() {
        System.out.println("Factura Nº: " + getNumeroFactura());
        System.out.println("Fecha: " + getFecha());
        System.out.println("Base Imponible: " + getBaseImponible() + " €");
        System.out.println("Total con IVA: " + getTotalConIVA() + " €");
    }
    
    public void actualizarBase(double nuevoImporte, String nuevaFecha) {
        setBaseImponible(nuevoImporte);
        setTotalConIVA(getBaseImponible() * 1.21);
    }
    
    public double getIVA() {
        return getTotalConIVA() - getBaseImponible();
    }
    
    public void marcarPagada() {
        System.out.println("Factura " + getNumeroFactura() + " marcada como PAGADA");
        // Este método podría hacer más cosas en el futuro
    }

    /**
     * @return the numeroFactura
     */
    private String getNumeroFactura() {
        return numeroFactura;
    }

    /**
     * @param numeroFactura the numeroFactura to set
     */
    private void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    /**
     * @return the fecha
     */
    private String getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    private void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the baseImponible
     */
    private double getBaseImponible() {
        return baseImponible;
    }

    /**
     * @param baseImponible the baseImponible to set
     */
    private void setBaseImponible(double baseImponible) {
        this.baseImponible = baseImponible;
    }

    /**
     * @return the totalConIVA
     */
    private double getTotalConIVA() {
        return totalConIVA;
    }

    /**
     * @param totalConIVA the totalConIVA to set
     */
    private void setTotalConIVA(double totalConIVA) {
        this.totalConIVA = totalConIVA;
    }
}



