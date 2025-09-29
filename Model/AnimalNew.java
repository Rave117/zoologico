package Model;

import javax.swing.*;
import java.io.File;


public class AnimalNew extends Animal {
    public AnimalNew(String nombre, int edad, int identificacion,File sonido,Especie especie) {
        super( nombre, edad, identificacion,sonido,especie);
    }

    public Animal crearAnimal(){
        String nombre= JOptionPane.showInputDialog(null, "Introduce el nombre: ");
        int identificacion=Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el identificacion: "));
        int edad= Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el edad: "));
        String especies = JOptionPane.showInputDialog("Introduce la especie (GATO, PERRO, VACA, DRAGON, ANTILOPE): ");
        Especie especie = Especie.valueOf(especies.toUpperCase());
        AnimalNew animalNuevo=new AnimalNew(nombre,edad,identificacion,null,especie );
        return animalNuevo;
    }
    public Animal ActualizarAnimal(int identificacion){
        String nombre= JOptionPane.showInputDialog(null, "Introduce el nombre: ");
        int edad= Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el edad: "));
        String especies = JOptionPane.showInputDialog("Introduce la especie (GATO, PERRO, VACA, DRAGON, ANTILOPE): ");
        Especie especie = Especie.valueOf(especies.toUpperCase());
        AnimalNew animalNuevo=new AnimalNew(nombre,edad,identificacion,null,especie );
        return animalNuevo;
    }
    @Override
    public void hacerSonido() {}
}
