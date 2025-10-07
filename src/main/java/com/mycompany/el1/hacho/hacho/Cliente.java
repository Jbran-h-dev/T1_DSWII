package com.mycompany.el1.hacho.hacho;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Cliente {
    
    public static void main(String args[]) {
        String iphost = "localhost";
        int puerto = 5000;
        ObjectInputStream in;
        ObjectOutputStream out;
        
        try {
            System.out.println("===========================================");
            System.out.println("  Cliente EmpreTalent S.A.C.");
            System.out.println("  Conectando al servidor...");
            System.out.println("===========================================\n");
            
            System.out.println(">>> Enviando datos del Empleado 1...\n");
            Socket sc1 = new Socket(iphost, puerto);
            out = new ObjectOutputStream(sc1.getOutputStream());
            in = new ObjectInputStream(sc1.getInputStream());
            
            Empleado empleado1 = new Empleado(
                "12345678",
                "Jacinta Rockefeller",
                2500.00,
                true
            );
            
            out.writeObject(empleado1);
            out.flush();
            
            double sueldoNeto1 = in.readDouble();
            
            System.out.println("===========================================");
            System.out.println("  RESULTADO EMPLEADO 1");
            System.out.println("===========================================");
            System.out.println("Documento de identidad: " + empleado1.getDni());
            System.out.println("Empleado: " + empleado1.getNombreCompleto());
            System.out.println("Sueldo Bruto: S/ " + String.format("%.2f", empleado1.getSueldoBruto()));
            System.out.println("Factor de cambio: Dscto por inasistencias a laborar");
            System.out.println("-------------------------------------------");
            System.out.println("Sueldo Final a pagar: S/ " + String.format("%.2f", sueldoNeto1));
            System.out.println("===========================================\n");
            
            sc1.close();
            
            Thread.sleep(1000);
            
            System.out.println(">>> Enviando datos del Empleado 2...\n");
            Socket sc2 = new Socket(iphost, puerto);
            out = new ObjectOutputStream(sc2.getOutputStream());
            in = new ObjectInputStream(sc2.getInputStream());
            
            Empleado empleado2 = new Empleado(
                "45678926",
                "Steven Choquehuanca",
                1900.00,
                false
            );
            
            out.writeObject(empleado2);
            out.flush();
            
            double sueldoNeto2 = in.readDouble();
            
            System.out.println("===========================================");
            System.out.println("  RESULTADO EMPLEADO 2");
            System.out.println("===========================================");
            System.out.println("Documento de identidad: " + empleado2.getDni());
            System.out.println("Empleado: " + empleado2.getNombreCompleto());
            System.out.println("Sueldo Bruto: S/ " + String.format("%.2f", empleado2.getSueldoBruto()));
            System.out.println("Factor de cambio: Bono por excelencia laboral");
            System.out.println("-------------------------------------------");
            System.out.println("Sueldo Final a pagar: S/ " + String.format("%.2f", sueldoNeto2));
            System.out.println("===========================================\n");
            
            sc2.close();
            
            Thread.sleep(1000);
            
            System.out.println(">>> Enviando datos del Empleado 3...\n");
            Socket sc3 = new Socket(iphost, puerto);
            out = new ObjectOutputStream(sc3.getOutputStream());
            in = new ObjectInputStream(sc3.getInputStream());
            
            Empleado empleado3 = new Empleado(
                "87654321",
                "María González Pérez",
                3000.00,
                false
            );
            
            out.writeObject(empleado3);
            out.flush();
            
            double sueldoNeto3 = in.readDouble();
            
            System.out.println("===========================================");
            System.out.println("  RESULTADO EMPLEADO 3");
            System.out.println("===========================================");
            System.out.println("Documento de identidad: " + empleado3.getDni());
            System.out.println("Empleado: " + empleado3.getNombreCompleto());
            System.out.println("Sueldo Bruto: S/ " + String.format("%.2f", empleado3.getSueldoBruto()));
            System.out.println("Factor de cambio: Bono por excelencia laboral");
            System.out.println("-------------------------------------------");
            System.out.println("Sueldo Final a pagar: S/ " + String.format("%.2f", sueldoNeto3));
            System.out.println("===========================================\n");
            
            sc3.close();
            
            System.out.println(">>> Todos los empleados han sido procesados exitosamente!");
            
        } catch (IOException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
