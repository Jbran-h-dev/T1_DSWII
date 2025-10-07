package com.mycompany.el1.hacho.hacho;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Servidor {
    
    public static void main(String args[]) {
        ServerSocket servidor = null;
        Socket sc = null;
        int puerto = 5000;
        ObjectInputStream in;
        ObjectOutputStream out;
        
        try {
            servidor = new ServerSocket(puerto);
            System.out.println("===========================================");
            System.out.println("  Servidor EmpreTalent S.A.C. iniciado!!");
            System.out.println("  Puerto: " + puerto);
            System.out.println("===========================================\n");
            
            while (true) {
                System.out.println(">>> Servidor esperando peticiones...\n");
                sc = servidor.accept();
                
                in = new ObjectInputStream(sc.getInputStream());
                out = new ObjectOutputStream(sc.getOutputStream());
                
                Empleado empleado = (Empleado) in.readObject();
                
                System.out.println("===========================================");
                System.out.println("  DATOS RECIBIDOS DEL EMPLEADO");
                System.out.println("===========================================");
                System.out.println("Documento de identidad: " + empleado.getDni());
                System.out.println("Empleado: " + empleado.getNombreCompleto());
                System.out.println("Sueldo Bruto: S/ " + String.format("%.2f", empleado.getSueldoBruto()));
                
                double sueldoBruto = empleado.getSueldoBruto();
                double descuento = 0;
                double bonificacion = 0;
                double sueldoNeto = 0;
                
                if (empleado.isFactorCambio()) {
                    descuento = sueldoBruto * 0.10;
                    sueldoNeto = sueldoBruto - descuento;
                    System.out.println("Factor de cambio: Dscto por inasistencias a laborar");
                    System.out.println("Descuento (10%): S/ " + String.format("%.2f", descuento));
                } else {
                    bonificacion = sueldoBruto * 0.07;
                    sueldoNeto = sueldoBruto + bonificacion;
                    System.out.println("Factor de cambio: Bono por excelencia laboral");
                    System.out.println("Bonificación (7%): S/ " + String.format("%.2f", bonificacion));
                }
                
                System.out.println("-------------------------------------------");
                System.out.println("Sueldo Final a pagar: S/ " + String.format("%.2f", sueldoNeto));
                System.out.println("===========================================\n");
                
                out.writeDouble(sueldoNeto);
                out.flush();
                
                sc.close();
                System.out.println(">>> Cliente desconectado y resultados enviados!!\n");
            }
        } catch (IOException ex) {
            Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, "Error al recibir objeto Empleado", ex);
        }
    }
}
