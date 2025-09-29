package Model;
import java.io.File;


public abstract class Animal {
    public String nombre;
    public int edad;
    public int identificacion;
    public File sonido;
    public Especie especie;

    public enum Especie {
        Antilpe, Vaca, Gato, DragonDeComodo, Perro;
    }

    public Animal(String nombre, int edad, int identificacion, File sonido, Especie especie) {
        this.nombre = nombre;
        this.edad = edad;
        this.identificacion = identificacion;
        this.sonido = sonido;
        this.especie = especie;
    }

    //getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }


    public int getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(int identificacion) {
        this.identificacion = identificacion;
    }

    public File getSonido() {
        return sonido;
    }

    public void setSonido(File sonido) {
        this.sonido = sonido;
    }

    public Especie getEspecie() {
        return especie;
    }

    public void setEspecie(Especie especie) {
        this.especie = especie;
    }

    public abstract void hacerSonido();

 }





