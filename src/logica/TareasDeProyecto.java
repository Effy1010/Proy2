package Logica;

import java.time.LocalDate;

/**
 *
 * @author amate
 */
public class TareasDeProyecto {

    private int idTarea;
    private int idProyecto;       
    private String nomTarea;
    private int idColaborador;    
    private LocalDate fechInicio;
    private LocalDate fechFin;
    private int duracion;         
    private EstadoTarea estado;   
    private int porcAvance;       
    private int estoNoHaceNada;
   
    public enum EstadoTarea {
        CREADA, INICIADA, EN_EJECUCION, REVISION, FINALIZADA
    }

   
    public TareasDeProyecto() {
        this.estado = EstadoTarea.CREADA;
        this.porcAvance = 0;
        this.idTarea = 0;
        this.idProyecto = 0;
        this.nomTarea = "";
        this.idColaborador = 0;
    }
//assasasassaas
    public TareasDeProyecto(int idTarea, int idProyecto, String nomTarea, int idColaborador) {
        this();
        this.idTarea = idTarea;
        this.idProyecto = idProyecto;
        this.nomTarea = nomTarea;
        this.idColaborador = idColaborador;
    }
    
    

    public void calcPorcTarea() {
        switch (this.estado) {
            case INICIADA:
                this.porcAvance = 25;
                break;
            case EN_EJECUCION:
                this.porcAvance = 50;
                break;
            case REVISION:
                this.porcAvance = 75;
                break;
            case FINALIZADA:
                this.porcAvance = 100;
                break;
            default: 
                this.porcAvance = 0;
        }
    }


    public boolean verificarColaborador(int idColab) {

        return idColab > 0; // esto dice que lo que hace es consultar el arrayList
    }

 
    public boolean verificarProyecto(int idProyecto) {
        
        return idProyecto > 0; //esto es similar a la vara de arriba 
    }

   
    public int getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(int idTarea) {
        this.idTarea = idTarea;
    }

    public int getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(int idProyecto) {
        if (verificarProyecto(idProyecto)) {
            this.idProyecto = idProyecto;
        } else {
            throw new IllegalArgumentException("¡El proyecto no existe!");
        }
    }

 

    public EstadoTarea getEstado() {
        return estado;
    }


    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
        calcPorcTarea(); // esto actualiza el porcentaje a la hora de que se cambia el estado de la mica 
    }

    public int getPorcAvance() {
        return porcAvance;
    }
    
    

}