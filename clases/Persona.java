package clases;

public class Persona {
    private String nombre;
    private int edad;
    // constructor de persona
    public  Persona (String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getnombre(){
        return nombre;
    }

    public void setnombre(String nombre){
        this.nombre = nombre;
    }

    public int getedad(){
        return  edad;
    }
    public void setedad(int edad){
        this.edad = edad;
    }
    // metodo para desplegar informacion
    public void despliegaInformacion(){
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}
