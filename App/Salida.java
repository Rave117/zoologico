package App;
import Model.Animal;
import Model.AnimalNew;
import Model.zoologico;
import javax.swing.*;
public class SalidaZoologico {

    public static void main(String[] args) {
        zoologico zoologico1= new zoologico();
            JOptionPane.showMessageDialog(null,"=====================================\n"
                    + "     BIENVENIDOS AL ZOOLÓGICO \n"
                    + "          Animales fantasticos\n"
                    + "=====================================\n"
                    + "Aquí encontrarás una gran variedad de animales.\n"
                    + "Explora, aprende y disfruta del sitio.");

            boolean salir = false;
        AnimalNew animal=new AnimalNew("",0,0,null,null);


        while (!salir) {

            // Botones
            String[] opciones = {
                    "Registrar Animal",
                    "Buscar Animal",
                    "Actualizar Animal",
                    "Eliminar Animal",
                    "Sonido Animal",
                    "Salir"
            };

            // Menu
            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una opción:",
                    "Menú Zoologico 🐾",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            //Opciones
            switch (seleccion) {
                case 0:
                    JOptionPane.showMessageDialog(null, "Registrar Animal seleccionado");
                    AnimalNew creador=new AnimalNew("",0,0,null,null);
                    Animal animal1=creador.crearAnimal();
                    zoologico1.registrarAnimal(animal1);
                    break;

                case 1:
                    JOptionPane.showMessageDialog(null, "Buscar Animal seleccionado");
                    int id=Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el id de el animal "));
                    Animal encontrada= zoologico1.buscarAnimal(id);
                    if(encontrada != null){
                        JOptionPane.showMessageDialog(null, " Animal encontrado " + "\n"+"ID: " + encontrada.getIdentificacion() + "\n" + "Nombre: " + encontrada.getNombre() + "\n" + "Especie: " + encontrada.getEspecie() + "\n" + "Edad: " + encontrada.getEdad());

                    }
                    else{
                        JOptionPane.showMessageDialog(null, "El id de el amimal no existe");
                    }
                    break;

                case 2: // Actualizar
                    int idActualizar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID de el animal a actualizar:"));
                    Animal existente = zoologico1.buscarAnimal(idActualizar);
                    if (existente != null) {
                        JOptionPane.showMessageDialog(null, "Ingrese los nuevos datos de el animal:");
                        Animal actualizada = new AnimalNew("",0,0,null,null).ActualizarAnimal(idActualizar);
                        zoologico1.actualizarAnimal(idActualizar, actualizada);
                    } else {
                        JOptionPane.showMessageDialog(null, " El animal no existe en el zoologico");
                    }
                    break;


                case 3: // Eliminar
                    int idEliminar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID de el animal a eliminar:"));
                    Animal mensaje = zoologico1.eliminarAnimal(idEliminar);
                    JOptionPane.showMessageDialog(null, mensaje);
                    break;
                case 4:// Sonido
                case 4: // Sonido Animal
                    int idSonido = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del animal para escuchar su sonido:"));
                    Animal animalSonido = zoologico1.buscarAnimal(idSonido);
                    if (animalSonido != null) {
                        animalSonido.hacerSonido(); // ← polimorfismo: ejecuta el sonido correcto
                    } else {
                        JOptionPane.showMessageDialog(null, "No existe un animal con ese ID.");
                    }
                    break;

                case 5:
                case JOptionPane.CLOSED_OPTION:
                    salir = true;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");

            }
        }
    }
}
