package es.etg.dam.partida;

import java.net.Socket;

import lombok.Data;

@Data
public class Jugador {

    private static final int META = 100;
    private String nombre;
    private int puntos;
    private Socket conexion;

    public Jugador(String nombre, Socket conexion) {
        this.nombre = nombre;
        this.puntos = 0;
        this.conexion = conexion;
    }

    public void sumar(int puntos) {
        this.puntos += puntos;
        if (this.puntos > META) {
            this.puntos = META;
        }
    }
}