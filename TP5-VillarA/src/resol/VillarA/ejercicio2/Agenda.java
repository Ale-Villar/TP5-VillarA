package resol.VillarA.ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contacto> contactos;
    private int tamañoMaximo;

    public Agenda() {
        this.tamañoMaximo = 10;
        this.contactos = new ArrayList<>();
    }

    public Agenda(int tamañoMaximo) {
        this.tamañoMaximo = tamañoMaximo;
        this.contactos = new ArrayList<>();
    }

    public void agregarContacto(Contacto c) {
        if (agendaLlena()) {
            System.out.println("Error: La agenda está llena.");
            return;
        }
        if (existeContacto(c)) {
            System.out.println("Error: Ya existe un contacto con ese teléfono.");
            return;
        }
        contactos.add(c);
        System.out.println("Contacto agregado con éxito.");
    }

    public boolean existeContacto(Contacto c) {
        for (Contacto guardado : contactos) {
            if (guardado.getTelefono().equals(c.getTelefono())) {
                return true;
            }
        }
        return false;
    }

    public void listarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
        } else {
            System.out.println("\n--- LISTA DE CONTACTOS ---");
            for (Contacto c : contactos) {
                System.out.println(c.toString());
            }
        }
    }

    public void buscaContacto(String nombre) {
        boolean encontrado = false;
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Teléfono de " + nombre + ": " + c.getTelefono());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ningún contacto con el nombre: " + nombre);
        }
    }

    public void eliminarContacto(Contacto c) {
        boolean eliminado = contactos.removeIf(guardado -> guardado.getTelefono().equals(c.getTelefono()));
        if (eliminado) {
            System.out.println("Contacto eliminado exitosamente.");
        } else {
            System.out.println("El contacto no existe en la agenda.");
        }
    }

    public boolean agendaLlena() {
        return contactos.size() >= tamañoMaximo;
    }

    public int espacioLibre() {
        return tamañoMaximo - contactos.size();
    }
}