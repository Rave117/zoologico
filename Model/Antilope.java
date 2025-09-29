package Model;

import java.io.File;

public class Antilope extends Animal {
    private String color;

    public Antilope(String nombre, int edad, int identificacion, File sonido, Especie especie) {
        super(nombre, edad, identificacion, sonido, especie);
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void hacerSonido() {
        System.out.println(" El " + getEspecie() + " hace muuuumeeee");

    }
}

