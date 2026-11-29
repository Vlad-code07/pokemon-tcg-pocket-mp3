package pokemontcg.Modelo.datos;

import java.util.ArrayList;
import java.util.List;

import pokemontcg.Modelo.cartas.Entrenador;
import pokemontcg.Modelo.cartas.Objeto;
import pokemontcg.Modelo.cartas.Soporte;

public class CatalogoEntrenadores {

    public static List<Entrenador> obtenerEntrenadores() {

        List<Entrenador> entrenadores = new ArrayList<>();

        // Cartas de objeto
        entrenadores.add(new Objeto("Poción"));
        entrenadores.add(new Objeto("Poké Ball"));
        entrenadores.add(new Objeto("Turbo Velocidad"));

        // Cartas de soporte
        entrenadores.add(new Soporte("Investigación del Profesor"));
        entrenadores.add(new Soporte("Misty"));

        return entrenadores;
    }
}
