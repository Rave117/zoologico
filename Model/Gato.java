package Model;

import java.io.File;

public class Gato  extends Animal {
    public Gato(String nombre, int edad, int identificacion, File sonido, Especie especie) {
        super( nombre, edad, identificacion, sonido, especie);
    }
    @Override
    public void hacerSonido() {
        System.out.println(" El"+ getEspecie() + " hace miauu");
    }
}

