package Model;
import java.io.File;

public class Vaca  extends Animal {
    public Vaca(String nombre, int edad, int identificacion, File sonido, Especie especie) {
        super( nombre, edad, identificacion, sonido, especie );
    }
    @Override
    public void hacerSonido() {
        System.out.println(" El " + getEspecie() + " hace muuuuuuuuuuu");
    }
}
