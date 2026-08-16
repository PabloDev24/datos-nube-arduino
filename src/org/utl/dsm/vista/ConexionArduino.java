/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.utl.dsm.vista;

import com.fazecast.jSerialComm.SerialPort;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Scanner;

/**
 *
 * @author juanp
 */
public class ConexionArduino {
        SerialPort puertoSerial;
    OutputStream salida;
    InputStream entrada;
    
 public void conexion(String puerto, int vel) {
        try {
            puertoSerial = SerialPort.getCommPort(puerto);
            puertoSerial.setBaudRate(vel);
            if (puertoSerial.openPort()) {
                entrada = puertoSerial.getInputStream();
                System.out.println("Puerto serial abierto con éxito.");
            } else {
                System.out.println("No se pudo abrir el puerto serial.");
            }
        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
    }

    
 public void abrirPuerto() {
    if (!puertoSerial.openPort()) {
        System.out.println("No se pudo abrir el puerto serial.");
        return;
    }
    System.out.println("Puerto serial abierto con éxito.");
}

    
 public void busDatos() {
    try {
        salida = puertoSerial.getOutputStream();
        entrada = puertoSerial.getInputStream();
        if (salida == null || entrada == null) {
            throw new IOException("No se pudieron obtener los flujos de entrada/salida.");
        }
    } catch (Exception e) {
        System.out.println("Error al inicializar los flujos de datos: " + e.getMessage());
        e.printStackTrace();
    }
}

    
    public void enviarDatosArduino(String c) throws IOException{
        salida.write(c.getBytes());
        salida.flush();
    }
 public String recibirArduino() {
        try {
            Scanner scanner = new Scanner(entrada);
            if (scanner.hasNextLine()) {
                return scanner.nextLine();
            }
        } catch (Exception e) {
            System.out.println("Error al recibir datos: " + e.getMessage());
        }
        return null;
    }
}


