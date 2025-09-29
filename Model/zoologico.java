package Model;
import java.io.File;
import java.util.ArrayList;

public class zoologico {
    private String nombre;
    private String direccion;
    private int numeroAnimales;
    private static ArrayList<Animal>listaAnimales;

    public zoologico( String nombre, int edad, int identificacion, ArrayList<Animal> animales) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.numeroAnimales = numeroAnimales;
        this.listaAnimales = new ArrayList<>();
    }

    public zoologico() {
        this.listaAnimales = new ArrayList<>();

    }


    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getNumeroAnimales() {
        return numeroAnimales;
    }
    public void setNumeroAnimales(int numeroAnimales) {
        this.numeroAnimales = numeroAnimales;
    }

    public ArrayList<Animal> getListaAnimales() {
        return listaAnimales;
    }
    public void setListaAnimales(ArrayList<Animal> listaAnimales) {
        this.listaAnimales = listaAnimales;
    }


    //buscar animal
    public Animal buscarAnimal (int identificacion) {
        for (Animal aux : listaAnimales) {
            if (aux.getIdentificacion() == identificacion) {
                aux.getEspecie();
                return aux;
            }
        }
        return null;
    }
    //agregar animal
    public Animal registrarAnimal(String nombre, int edad, int id, Animal.Especie especie, File sonido) {
       Animal animalEncontrado=buscarAnimal(id);
        for (Animal aux : listaAnimales) {
            if (animalEncontrado == null) {
                AnimalNew animal = new AnimalNew(nombre, edad,id, sonido, especie);
                listaAnimales.add(animal);

            } else {
                System.out.println("El animal ya existe");

            }
        }
            return animalEncontrado;

    }
    //actualizar animal
    public Animal actualizarAnimal (String nombre, int edad, int identificacion, String especie, File sonido) {
        Animal animal = buscarAnimal(identificacion);
        if (animal != null) {
            animal.setNombre(nombre);
            animal.setEdad(edad);
        } else {
            System.out.println("El animal no existe");
        }
        return null;
    }
    //eliminar mascota
    public Animal eliminarAnimal (int identificacion) {
        Animal animal = buscarAnimal(identificacion);
        if (animal != null) {
            listaAnimales.remove(animal);
        }
        return null;
    }
}
