/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.time.LocalDate;

/**
 *
 * @author amate
 */
public class Colaborador extends Persona{
    
    private int idColaborador;
    private int puestoColab;
    private String especialidad;

    public Colaborador(int idColaborador, int puestoColab, String especialidad, int cedula, String nombre, String direccion, LocalDate fechaNac, LocalDate fechaIngreso, int telefono, String email) {
        super(cedula, nombre, direccion, fechaNac, fechaIngreso, telefono, email);
        this.idColaborador = idColaborador;
        this.puestoColab = puestoColab;
        this.especialidad = especialidad;
    }

    public Colaborador() {
        super();
        this.idColaborador = 0;
        this.puestoColab = 0;
        this.especialidad = "";
    }

    public int getIdColaborador() {
        return idColaborador;
    }

    public void setIdColaborador(int idColaborador) {
        this.idColaborador = idColaborador;
    }

    public int getPuestoColab() {
        return puestoColab;
    }

    public void setPuestoColab(int puestoColab) {
        this.puestoColab = puestoColab;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    
    

    

    
    
    

    @Override
    public String mostrarInformacion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
