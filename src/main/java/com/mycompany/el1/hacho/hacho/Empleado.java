package com.mycompany.el1.hacho.hacho;

import java.io.Serializable;

public class Empleado implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String dni;
    private String nombreCompleto;
    private double sueldoBruto;
    private boolean factorCambio;
    
    public Empleado() {
    }
    
    public Empleado(String dni, String nombreCompleto, double sueldoBruto, boolean factorCambio) {
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
        this.sueldoBruto = sueldoBruto;
        this.factorCambio = factorCambio;
    }
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public double getSueldoBruto() {
        return sueldoBruto;
    }
    
    public void setSueldoBruto(double sueldoBruto) {
        this.sueldoBruto = sueldoBruto;
    }
    
    public boolean isFactorCambio() {
        return factorCambio;
    }
    
    public void setFactorCambio(boolean factorCambio) {
        this.factorCambio = factorCambio;
    }
    
    @Override
    public String toString() {
        return "Empleado{" +
                "dni='" + dni + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", sueldoBruto=" + sueldoBruto +
                ", factorCambio=" + factorCambio +
                '}';
    }
}
